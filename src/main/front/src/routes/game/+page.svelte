<script lang="ts">
  import { onMount } from "svelte";
  import { goto } from "$app/navigation";

  const BASE_URL = "http://localhost:8080/api";

  let GRID_LENGTH = 10;
  let GRID_WIDTH = 22;
  let CELL_SIZE = 32;

  type GridCell = {
    x: number;
    y: number;
    type: string; // "EMPTY", "WALL", "TURRET", "TRAP"
  };

  type ShopItem = {
    id: string;
    name: string;
    price: number;
    level: number;
    maxLevel: number;
  };

  let grid: GridCell[][] = [];
  let shopOpen = false;
  let shopItems: ShopItem[] = [];
  let selectedCell: GridCell | null = null;

  // Fetch global info
  async function fetchGlobal() {
    try {
      const res = await fetch(`${BASE_URL}/Global`);
      const global = await res.json();
      GRID_LENGTH = global[0];
      GRID_WIDTH = global[1];
      CELL_SIZE = 32 * 18 / GRID_LENGTH;
    } catch (err) {
      console.error("Failed to fetch global:", err);
    }
  }

  // Fetch the full grid from backend
  async function fetchGrid() {
    try {
      const res = await fetch(`${BASE_URL}/grid`);
      grid = await res.json();
    } catch (err) {
      console.error("Failed to fetch grid:", err);
    }
  }

  // Open shop overlay for a cell
  async function handleCellClick(cell: GridCell) {
    selectedCell = cell;
    shopOpen = true;

    try {
      const res = await fetch(`${BASE_URL}/shop/${cell.x}/${cell.y}`);
      shopItems = await res.json();
    } catch (err) {
      console.error("Failed to fetch shop:", err);
    }
  }

  // Buy a shop item
  async function buy(item: ShopItem) {
    if (!selectedCell) return;

    try {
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

      // Refresh grid to show new color
      await fetchGrid();
    } catch (err) {
      console.error("Failed to buy item:", err);
    }
  }

  onMount(async () => {
    await fetchGlobal();
    await fetchGrid();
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
    padding: 1.5rem;
    background: linear-gradient(180deg, rgba(20, 10, 40, 0.95), rgba(10, 5, 25, 0.95));
    border-radius: 14px;
    box-shadow: 0 0 25px rgba(127, 90, 240, 0.4), inset 0 0 30px rgba(45, 226, 230, 0.1);
    border: 1px solid rgba(127, 90, 240, 0.4);
  }

  .grid {
    display: grid;
    grid-template-columns: repeat(var(--grid-width), var(--cell-size));
    grid-template-rows: repeat(var(--grid-length), var(--cell-size));
    gap: 1px;
    background: rgba(127, 90, 240, 0.3);
    padding: 1px;
  }

  .cell {
    width: var(--cell-size);
    height: var(--cell-size);
    border: none;
    padding: 0;
    margin: 0;
    cursor: pointer;
  }

  .cell.EMPTY { background: rgba(5,1,13,0.9); }
  .cell.WALL { background: #ff2f2f; }
  .cell.TURRET { background: #2f8fff; }
  .cell.TRAP { background: #ffd700; }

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
    box-shadow: 0 0 30px rgba(45,226,230,0.4);
  }

  .shop h2 {
    margin-bottom: 1rem;
    color: var(--neon-cyan);
  }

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
</style>

<div class="container">
  <div class="game-box">
    <div
      class="grid"
      style="--grid-length: {GRID_LENGTH}; --grid-width: {GRID_WIDTH}; --cell-size: {CELL_SIZE}px;"
    >
      {#each grid as row}
        {#each row as cell}
          <button
            type="button"
            class="cell {cell.type}"
            on:click={() => handleCellClick(cell)}
            title={`(${cell.y}, ${cell.x})`}
          ></button>
        {/each}
      {/each}
    </div>

    {#if shopOpen}
      <div class="overlay" on:click={() => (shopOpen = false)}>
        <div class="shop" on:click|stopPropagation>
          <h2>Shop</h2>
          {#each shopItems as item}
            <button class="shop-item" on:click={() => buy(item)}>
              <strong>{item.name}</strong>
              <span>Lvl {item.level}/{item.maxLevel}</span>
              <span class="price">{item.price} 💰</span>
            </button>
          {/each}
          <button class="cancel" on:click={() => (shopOpen = false)}>
            Cancel
          </button>
        </div>
      </div>
    {/if}

    <button on:click={() => goto("/menu")} style="margin-top:1rem;">Go back to Menu</button>
  </div>
</div>
