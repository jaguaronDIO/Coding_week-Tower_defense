<script lang="ts">
  import { onMount } from 'svelte';
  import { goto } from "$app/navigation";

  const BASE_URL = "http://localhost:8080/api";

  let GRID_LENGTH = 10;
  let GRID_WIDTH = 22;
  let CELL_SIZE = 32;
  let CASE_HEIGHT = 5;
  let CASE_WIDTH = 5;

  let canUpgrade = false;

  type ShopItem = {
    id: string;
    name: string;
    price: number;
    level: number;
    maxLevel: number;
  };

  type GridCell = {
    x: number;
    y: number;
    type: string;
  };

  type WaveState = {
    inBattle: boolean;
    inWaves: boolean;
    currentWave: number;
  };

  const unitSpriteMap: Record<string, string> = {
    CORPO: "/sprites/Units/corpoRight1.png",
    SBIRE: "/sprites/Units/sbire.png",
    STAN : "/sprites/Units/stan.png",
    MERC : "/sprites/Units/merc.png",
    STAGIAIRES : "/sprites/Units/stagiaire.png"
  };


  type Unit = {
    x: number;
    y: number;
    type: string;
  };

  type PlayerState = {
    money: number;
    health: number;
  };

  type GameEndState = {
    ended: boolean;
    win: boolean;
    stars: number;
  };

  type SessionState = {
    level: number;
    currentLevel: number;
    stars: number[];
  };

  let session: SessionState | null = null;

  async function fetchSession() {
    const res = await fetch(`${BASE_URL}/session`);
    session = await res.json();
  }

  let gameEnd: GameEndState | null = null;


  let playerState: PlayerState | null = null;

  let heroes: Unit[] = [];
  let monsters: Unit[] = [];
  const UNIT_SCALE = 0.2; // 1/5th of a cell
  $: UNIT_SIZE = CELL_SIZE * UNIT_SCALE;

  let paths: number[][][] = []; 
  // paths[pathIndex][stepIndex] = [x, y]






  let grid: GridCell[][] = [];
  let shopOpen = false;
  let shopItems: ShopItem[] = [];
  let selectedCell: { x: number; y: number } | null = null;
  let waveState: WaveState | null = null;
  let waveInterval: number | null = null;

  let sellRefund = 0;

  let upgradeValue = 0;


  const spriteMap: Record<string, string> = {
    EMPTY: "/sprites/Map/iron.jpg",
    WALL: "/sprites/Posables/wall.JPG",
    MACHINEGUNTURRET: "/sprites/Posables/turret.jpeg",
    SPIKETRAP: "/sprites/Posables/spikeTrap.jpg",
    ENTRANCE: "/sprites/Posables/entrance.jpg",
    OLDTECH: "/sprites/Posables/oldTech.jpg",
    SBIRESPAWNER: "/sprites/Posables/mobSpawner.jpg",
    CALTROP : "/sprites/Posables/chausseTrap.png",
    LANDMINE : "/sprites/Posables/mine.png",
    STAGIAIRESPAWNER : "/sprites/Posables/stagiaireSpawner.png",
    DOWNBASETURRET : "/sprites/Posables/turretDown.png",
    UPBASETURRET : "/sprites/Posables/turretUp.png",
    LEFTBASETURRET : "/sprites/Posables/turretLeft.png",
    RIGHTBASETURRET : "/sprites/Posables/turretRight.png",
    ROCKETTURRET : "/sprites/Posables/rocketLaucher.jpeg"
  };

  const MAX_GRID_PIXEL_SIZE = 800; // maximum width/height for grid display
  const CLOCK = 16;

  async function fetchGlobal() {
    try {
      const res = await fetch(`${BASE_URL}/Global`);
      const global = await res.json();
      GRID_LENGTH = global[0];
      GRID_WIDTH = global[1];
      CASE_HEIGHT = global[2];
      CASE_WIDTH = global[3];

      // Calculate CELL_SIZE dynamically
      const sizeByWidth = Math.floor(MAX_GRID_PIXEL_SIZE / GRID_WIDTH);
      const sizeByHeight = Math.floor(MAX_GRID_PIXEL_SIZE / GRID_LENGTH);
      CELL_SIZE = Math.min(sizeByWidth, sizeByHeight);
    } catch (err) {
      console.error("Failed to fetch global:", err);
    }
  }

  async function fetchPlayerState() {
    try {
      const res = await fetch(`${BASE_URL}/player/state`);
      playerState = await res.json();
    } catch (err) {
      console.error("Failed to fetch player state:", err);
    }
  }


  async function fetchGrid() {
    try {
      const res = await fetch(`${BASE_URL}/grid`);
      grid = await res.json();
    } catch (err) {
      console.error("Failed to fetch grid:", err);
    }
  }

  async function handleCellClick(cell: GridCell) {
    selectedCell = cell;
    shopOpen = true;

    const res = await fetch(`${BASE_URL}/shop/${cell.x}/${cell.y}`);
    shopItems = await res.json();
    const res2 = await fetch(`${BASE_URL}/getPrice/${cell.x}/${cell.y}`);
    sellRefund = await res2.json();
    const res3 = await fetch(`${BASE_URL}/GetValue/${cell.x}/${cell.y}`);
    upgradeValue = await res3.json();
    const res4 = await fetch(`${BASE_URL}/canUpgrade/${cell.x}/${cell.y}`);
    canUpgrade = await res4.json();
  }

  async function buy(item: ShopItem) {
    if (!selectedCell) return;

    await fetch(`${BASE_URL}/shop/buy`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        x: selectedCell.x,
        y: selectedCell.y,
        type: item.id
      })
    });

    shopOpen = false;
    selectedCell = null;

    await fetchGrid();
  }

  async function reset() {
    await fetch(`${BASE_URL}/reset`, {
      method: "POST",
    });

    await fetchGrid();
  }

  async function fetchWaveState() {
    try {
      const res = await fetch(`${BASE_URL}/wave/state`);
      waveState = await res.json();
    } catch (err) {
      console.error("Failed to fetch wave state:", err);
    }
  }

  async function startWave() {
    await fetch(`${BASE_URL}/wave/start`, {
      method: "POST"
    });

    await fetchWaveState();
  }

  import { onDestroy } from "svelte";

  onDestroy(() => {
    if (waveInterval) clearInterval(waveInterval);
  });

  async function fetchUnits() {
    const [heroesRes, monstersRes] = await Promise.all([
      fetch(`${BASE_URL}/heroes`),
      fetch(`${BASE_URL}/monsters`)
    ]);

    heroes = await heroesRes.json();
    monsters = await monstersRes.json();
  }

  async function updateGame() {
    await fetch(`${BASE_URL}/updateGame`, {
      method: "POST"
    });
  }

  async function sell() {
    if (!selectedCell) return;

    await fetch(`${BASE_URL}/sell`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        x: selectedCell.x,
        y: selectedCell.y
      })
    });

    shopOpen = false;
    selectedCell = null;

    await fetchGrid();
    await fetchPlayerState();
  }

  async function fetchGameEnd() {
    const res = await fetch(`${BASE_URL}/game/end`);
    gameEnd = await res.json();
  }

  async function replay() {
    await reset();
    window.location.href = '/game';
  }


    async function gameFinished() {
    //TODO : aaa
    await fetch(`${BASE_URL}/gameFinished`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
    });
  }
  async function fetchPaths() {
    const res = await fetch(`${BASE_URL}/getPaths`);
    let tmp = await res.json();
    if (tmp != null){
      paths = tmp
    }
  }

  $: pathCells = new Set<string>();

  $: {
    pathCells.clear();
    for (const path of paths) {
      for (const [x, y] of path) {
        pathCells.add(`${x},${y}`);
      }
    }
  }

  const PATH_SPRITE = "/sprites/Map/bitume.jpg";

  function getCellSprite(cell: GridCell) {
    const key = `${cell.x},${cell.y}`;

    // Only override EMPTY cells
    if (cell.type === "EMPTY" && pathCells.has(key)) {
        return PATH_SPRITE;
    }

    return spriteMap[cell.type] || spriteMap.EMPTY;
  }

  async function upgrade() {
    if (!selectedCell) return;

    await fetch(`${BASE_URL}/upgrade/${selectedCell.x}/${selectedCell.y}`, {
      method: "POST"
    });

    shopOpen = false;
    selectedCell = null;

    await fetchGrid();
    await fetchPlayerState();
  }



  onMount(async () => {
    await fetchGlobal();
    await fetchGrid();
    await fetchWaveState();
    await fetchUnits();
    await fetchPlayerState();
    await fetchSession();
    await fetchPaths();

    waveInterval = window.setInterval(async () => {
      await updateGame();
      await fetchGrid();
      await fetchWaveState();
      await fetchUnits();
      await fetchPlayerState();
      await fetchGameEnd();
      if (!gameEnd?.ended) {
        if (waveState != null){
          if (!waveState.inBattle){
            await fetchPaths();
          }
        }
      }
      if (gameEnd?.ended) {
        gameFinished();
        if (waveInterval != null){
          clearInterval(waveInterval);
          waveInterval = null; 
        }
      }
    }, CLOCK);
  });



</script>

<style>
  .container {
    min-height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 2rem;
  }

  .game-box {
    position: relative;
    background: linear-gradient(180deg, rgba(20,10,40,0.95), rgba(10,5,25,0.95));
    border-radius: 14px;
    padding: 1rem;
    box-shadow: 0 0 25px rgba(127,90,240,0.4), inset 0 0 30px rgba(45,226,230,0.1);
    border: 1px solid rgba(127,90,240,0.4);
  }

  .cell-btn {
    padding: 0;
    border: none;
    background: none;
    cursor: pointer;
    display: block;
    width: var(--cell-size);
    height: var(--cell-size);
  }

  .cell-img {
    width: var(--cell-size);
    height: var(--cell-size);
    object-fit: cover;
    display: block;
  }

  .overlay {
    position: fixed;
    inset: 0;
    background: rgba(0,0,0,0.7);
    display: flex;
    align-items: center;
    justify-content: center;
    z-index: 50;
  }

  .shop {
    background: linear-gradient(180deg, #140a28, #090313);
    padding: 1.5rem;
    border-radius: 12px;
    width: 320px;

    max-height: 80vh;              /* IMPORTANT */
    display: flex;
    flex-direction: column;

    box-shadow: 0 0 30px rgba(45,226,230,0.4);
  }

  .shop-items {
    overflow-y: auto;              /* SCROLL HERE */
    flex: 1;                       /* Take remaining space */
    margin-bottom: 0.75rem;
    padding-right: 4px;            /* Avoid scrollbar overlap */
  }

  .shop-items::-webkit-scrollbar {
    width: 6px;
  }

  .shop-items::-webkit-scrollbar-track {
    background: rgba(255, 255, 255, 0.05);
  }

  .shop-items::-webkit-scrollbar-thumb {
    background: rgba(45,226,230,0.5);
    border-radius: 4px;
  }



  .shop h2 { margin-bottom: 1rem; color: var(--neon-cyan); }
  .shop-item {
    display: flex;
    flex-direction: column;
    gap: 4px;
    padding: 0.75rem;
    margin-bottom: 0.5rem;
    background: rgba(45,226,230,0.1);
    border: 1px solid rgba(45,226,230,0.3);
    cursor: pointer;
  }
  .shop-item:hover { background: rgba(45,226,230,0.25); }
  .price { align-self: flex-end; color: var(--neon-pink); }
  .cancel { margin-top: 1rem; width: 100%; }

  .grid-wrapper {
  position: relative;
}

.grid {
    display: grid;
    grid-template-columns: repeat(var(--grid-width), var(--cell-size));
    grid-template-rows: repeat(var(--grid-length), var(--cell-size));
    gap: 1px;
    z-index: 1;
  }

  .units-layer {
    position: absolute;
    inset: 0;
    pointer-events: none;
    z-index: 2;
  }

  .unit {
    position: absolute;
    width: var(--unit-size);
    height: var(--unit-size);
    image-rendering: pixelated;
  }

  .hud {
    display: flex;
    justify-content: space-between;
    margin-bottom: 0.75rem;
    padding: 0.5rem 0.75rem;
    background: rgba(0,0,0,0.4);
    border-radius: 8px;
    color: white;
    font-weight: bold;
  }

  .hud-item {
    display: flex;
    align-items: center;
    gap: 0.4rem;
  }

  .shop-money {
    margin-bottom: 0.75rem;
    padding: 0.5rem;
    background: rgba(255, 215, 0, 0.15);
    border: 1px solid rgba(255, 215, 0, 0.4);
    border-radius: 6px;
    color: gold;
    font-weight: bold;
    text-align: center;
  }

  .shop-item.sell {
    background: rgba(255, 80, 80, 0.15);
    border: 1px solid rgba(255, 80, 80, 0.5);
  }

  .shop-item.sell:disabled {
    opacity: 0.4;
    cursor: not-allowed;
  }

  .shop h2 {
    text-align: center;
  }

  .shop button {
    width: 100%;
    margin-top: 0.5rem;
  }

  .shop-item.upgrade {
    background: rgba(80, 160, 255, 0.15);
    border: 1px solid rgba(80, 160, 255, 0.5);
  }



</style>

<div class="container">
  <div class="game-box">

    {#if playerState}
      <div class="hud">
        <div class="hud-item">❤️ {playerState.health}</div>
        <div class="hud-item">💰 {playerState.money}</div>
      </div>
    {/if}

    <div class="grid-wrapper" style="--grid-length: {GRID_LENGTH}; --grid-width: {GRID_WIDTH}; --cell-size: {CELL_SIZE}px;">
      <div
        class="grid"
        
      >
        {#each grid as row}
          {#each row as cell}
            <button
              class="cell-btn"
              on:click={() => handleCellClick(cell)}
              title={`(${cell.x}, ${cell.y})`}
              type="button"
            >
              <img
                class="cell-img"
                src={getCellSprite(cell)}
                alt={cell.type}
              />
            </button>
          {/each}
        {/each}
      </div>

      <div class="units-layer">
        {#each heroes as hero}
        {#if hero.x <= CASE_HEIGHT }
          <img
            class="unit"
            src={unitSpriteMap[hero.type]}
            style="
              width: {UNIT_SIZE}px;
              height: {UNIT_SIZE}px;
              left: {hero.y * CELL_SIZE/CASE_HEIGHT }px;
              top: {hero.x * CELL_SIZE/CASE_HEIGHT + (CELL_SIZE/CASE_HEIGHT)*(CASE_HEIGHT/2-2)}px;
            "
            alt={hero.type}
          />
          {/if}
        {#if hero.x > CASE_HEIGHT }
          <img
            class="unit"
            src={unitSpriteMap[hero.type]}
            style="
              width: {UNIT_SIZE}px;
              height: {UNIT_SIZE}px;
              left: {hero.y * CELL_SIZE/CASE_HEIGHT }px;
              top: {hero.x * CELL_SIZE/CASE_HEIGHT + (CELL_SIZE/CASE_HEIGHT)*(CASE_HEIGHT/2-1)}px;
            "
            alt={hero.type}
          />
        {/if}
        {/each}

        {#each monsters as monster}
          <img
            class="unit"
            src={unitSpriteMap[monster.type]}
            style="
              width: {UNIT_SIZE}px;
              height: {UNIT_SIZE}px;
              left: {monster.y * CELL_SIZE/CASE_HEIGHT + (CELL_SIZE/CASE_HEIGHT)*(CASE_HEIGHT/2-1)}px;
              top: {monster.x * CELL_SIZE/CASE_HEIGHT + (CELL_SIZE/CASE_HEIGHT)*(CASE_HEIGHT/2-1)}px;
            "
            alt={monster.type}
          />
        {/each}
      </div>

    </div>

    <div style="margin-top: 1rem; display: flex; gap: 1rem; align-items: center;">
  {#if waveState}
    <div>
        <strong>Wave:</strong> {waveState.currentWave}
          {#if waveState.inBattle}
            <span style="color: red; margin-left: 0.5rem;">⚔ In Battle</span>
          {:else}
            <span style="color: lime; margin-left: 0.5rem;">🛠 Build Phase</span>
          {/if}
        </div>

        <button
          on:click={startWave}
          disabled={waveState.inBattle}
        >
          Start Wave
        </button>
      {/if}
    </div>


    {#if shopOpen}
      <div 
        class="overlay" 
        on:click={() => shopOpen = false}
        on:keydown={(e) => e.key === 'Escape' && (shopOpen = false)}
        role="button"
        tabindex="0"
      >
        <div class="shop" on:click|stopPropagation on:keydown|stopPropagation role="dialog" aria-labelledby="shop-title" tabindex="-1">
          <h2 id="shop-title">Shop</h2>
          {#if playerState}
            <div class="shop-money">
              💰 Your money: {playerState.money}
            </div>
          {/if}

          <div class="shop-items">
            {#each shopItems as item}
              <button class="shop-item" on:click={() => buy(item)} type="button">
                <strong>{item.name}</strong>
                {#if item.maxLevel != 0}
                  <span>Lvl {item.level}/{item.maxLevel}</span>
                {/if}
                <span class="price">{item.price} 💰</span>
              </button>
            {/each}
          </div>

          
          <button
            class="shop-item upgrade"
            on:click={upgrade}
            disabled={!canUpgrade}
          >
            <strong>Upgrade</strong>
            <span class="price">⬆ Improve structure for {upgradeValue}</span>
          </button>


          <button
            class="shop-item sell"
            on:click={sell}
            type="button"
          >
            <strong>Sell</strong>
            <span class="price">{sellRefund} 💰 Refund</span>
          </button>
          <button class="cancel" on:click={() => shopOpen = false} type="button">Cancel</button>
        </div>
      </div>
    {/if}

    {#if gameEnd?.ended}
    <div class="overlay">
      <div class="shop">
        {#if gameEnd.win}
          <h2>🎉 Victory!</h2>

          <div style="font-size: 1.5rem; margin: 1rem 0;">
            {Array(gameEnd.stars).fill("⭐").join("")}
          </div>

          <button on:click={replay} data-sveltekit-reload>
            Replay
          </button>

          <button on:click={async () => {
             const end = gameEnd!;
            await fetch(`${BASE_URL}/session/select/${end.stars > 0 ? session!.currentLevel + 1 : session!.currentLevel}`, { method: "POST" });
            replay();
          }}>
            Next Level
          </button>

        {:else}
          <h2>💀 Defeat</h2>

          <button on:click={replay}>
            Retry
          </button>
        {/if}

        <button on:click={() => goto("/menu")}>
          Back to Menu
        </button>
      </div>
    </div>
  {/if}


    <button on:click={() => goto("/menu")} style="margin-top:1rem;">Go back to Menu</button>
    <button on:click={() => reset()} style="margin-top:1rem;">Reset Game</button>
  </div>
</div>