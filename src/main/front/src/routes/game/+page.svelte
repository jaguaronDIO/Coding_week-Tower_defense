<script>
  import { goto } from "$app/navigation";

  // Grid size
  const GRID_LENGTH = 10;
  const GRID_WIDTH = 22;
  const CELL_SIZE = 32*18/GRID_LENGTH

  // Create a 32x32 grid data structure
  const grid = Array.from({ length: GRID_LENGTH }, (_, y) =>
    Array.from({ length: GRID_WIDTH }, (_, x) => ({ x, y }))
  );

  /**
   * @param {{ x: any; y: any; }} cell
   */
  function handleCellClick(cell) {
    console.log(`Clicked cell (${cell.x}, ${cell.y})`);
    // Later: place wall / turret / trap
  }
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
    box-shadow:
      0 0 25px rgba(127, 90, 240, 0.4),
      inset 0 0 30px rgba(45, 226, 230, 0.1);
    border: 1px solid rgba(127, 90, 240, 0.4);
  }

  .game-box::before {
    content: '';
    position: absolute;
    inset: -2px;
    border-radius: 16px;
    background: linear-gradient(120deg, var(--neon-pink), var(--neon-cyan), var(--neon-purple));
    opacity: 0.4;
    z-index: -1;
    filter: blur(14px);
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
    appearance: none;
    border: none;
    padding: 0;
    margin: 0;
    background: rgba(5, 1, 13, 0.9);
    cursor: pointer;
  }


  .cell:hover {
    background: rgba(45, 226, 230, 0.25);
    box-shadow: inset 0 0 6px rgba(45, 226, 230, 0.6);
  }
</style>

<div class="container">
  <div class="game-box">
    <div class="grid" style="--grid-length: {GRID_LENGTH}; --grid-width: {GRID_WIDTH}; --cell-size: {CELL_SIZE}px;">
      {#each grid as row}
        {#each row as cell}
          <button
          type="button"
          class="cell"
          on:click={() => handleCellClick(cell)}
          title={`(${cell.y}, ${cell.x})`}
        ></button>

        {/each}
      {/each}
    </div>
  
  <button on:click={()=>goto("/menu")}>Go back to Menu </button>
  </div>
</div>
