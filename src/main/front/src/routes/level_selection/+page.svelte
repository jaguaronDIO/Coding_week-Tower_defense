<script>
  import { goto } from '$app/navigation';

  // Mock levels list
  const levels = Array.from({ length: 10 }, (_, i) => i + 1);

  /**
   * @param {number} level
   */
  function selectLevel(level) {
    alert(`Level ${level} selected (demo)`);
  }
</script>

<style>
  .container {
    min-height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 2rem;
    font-family: 'Orbitron', system-ui, sans-serif;
    color: var(--text);
  }

  .levels-box {
    position: relative;
    background: linear-gradient(180deg, rgba(20, 10, 40, 0.9), rgba(10, 5, 25, 0.9));
    padding: 2.5rem 2rem;
    border-radius: 12px;
    width: 100%;
    max-width: 420px;
    box-shadow:
      0 0 20px rgba(127, 90, 240, 0.4),
      inset 0 0 30px rgba(45, 226, 230, 0.1);
    border: 1px solid rgba(127, 90, 240, 0.4);
  }

  .levels-box::before {
    content: '';
    position: absolute;
    inset: -2px;
    border-radius: 14px;
    background: linear-gradient(120deg, var(--neon-pink), var(--neon-cyan), var(--neon-purple));
    opacity: 0.6;
    z-index: -1;
    filter: blur(12px);
  }

  h1 {
    text-align: center;
    margin-bottom: 2rem;
    font-size: 1.6rem;
    color: var(--neon-cyan);
    text-shadow: 0 0 10px rgba(45, 226, 230, 0.8);
  }

  ul {
    list-style: none;
    padding: 0;
    margin: 0;
    display: flex;
    flex-direction: column;
    gap: 0.75rem;
  }

  li button {
    width: 100%;
  }
</style>

<div class="container">
  <div class="levels-box">
    <h1>Select Level</h1>

    <ul>
      {#each levels as level}
        <li>
          <button on:click={() => selectLevel(level)}>
            Level {level}
          </button>
        </li>
      {/each}
    </ul>
  </div>
</div>