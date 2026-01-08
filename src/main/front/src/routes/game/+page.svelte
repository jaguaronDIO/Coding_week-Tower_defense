<script lang="ts">
  import { onMount } from 'svelte';
  import { goto } from "$app/navigation";



  var GRID_LENGTH = 10;
  var GRID_WIDTH = 22;

  var GLOBAL : number[] = [];

  async function fetchGlobal() {
    try {
      const res = await fetch(`${BASE_URL}/Global`);
      GLOBAL = await res.json();
      GRID_LENGTH = GLOBAL[0];
      GRID_WIDTH = GLOBAL[1];
    } catch (err) {
      console.error("Failed to fetch global:", err);
    }
  }

  fetchGlobal();
  const CELL_SIZE = 32*18/GRID_LENGTH;

  let grid = Array.from({ length: GRID_LENGTH }, (_, y) =>
    Array.from({ length: GRID_WIDTH }, (_, x) => null)
  );

  const BASE_URL = "http://localhost:8080/api";

  // Fetch grid from backend
  async function fetchGrid() {
    try {
      const res = await fetch(`${BASE_URL}/grid`);
      grid = await res.json();
    } catch (err) {
      console.error("Failed to fetch grid:", err);
    }
  }


  async function handleCellClick(cell: { x: any; y: any; }) {
    const type = "WALL"; // For testing, always place WALL
    try {
      const res = await fetch(`${BASE_URL}/grid/place`, {
        method: 'POST',
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ x: cell.x, y: cell.y, type })
      });
      const data = await res.json();
      // Update local grid immediately
      grid[cell.y][cell.x] = data.type;
    } catch (err) {
      console.error("Failed to place cell:", err);
    }
  }

  onMount(() => {
    fetchGrid();
  });
</script>

<style>
  .container { min-height: 100vh; display: flex; align-items: center; justify-content: center; padding: 2rem; }
  .game-box { position: relative; padding: 1.5rem; background: linear-gradient(180deg, rgba(20,10,40,0.95), rgba(10,5,25,0.95)); border-radius: 14px; box-shadow: 0 0 25px rgba(127,90,240,0.4), inset 0 0 30px rgba(45,226,230,0.1); border: 1px solid rgba(127,90,240,0.4); }
  .grid { display: grid; grid-template-columns: repeat(var(--grid-width), var(--cell-size)); grid-template-rows: repeat(var(--grid-length), var(--cell-size)); gap: 1px; background: rgba(127,90,240,0.3); padding: 1px; }
  .cell { width: var(--cell-size); height: var(--cell-size); border: none; padding: 0; margin: 0; cursor: pointer; }
  .cell.empty { background: rgba(5,1,13,0.9); }
  .cell.WALL { background: #ff2f2f; }
  .cell.TURRET { background: #2f8fff; }
  .cell.TRAP { background: #ffd700; }
</style>

<div class="container">
  <div class="game-box">
    <div class="grid" style="--grid-length: {GRID_LENGTH}; --grid-width: {GRID_WIDTH}; --cell-size: {CELL_SIZE}px;">
      {#each grid as row, y}
        {#each row as cell, x}
          <button
            type="button"
            class="cell {cell || 'empty'}"
            on:click={() => handleCellClick({ x, y })}
            title={`(${y}, ${x})`}
          ></button>
        {/each}
      {/each}
    </div>

    <button on:click={() => goto("/menu")} style="margin-top:1rem;">Go back to Menu</button>
  </div>
</div>
