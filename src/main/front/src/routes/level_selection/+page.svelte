<script lang="ts">
  import { onMount } from 'svelte';
  import { goto } from '$app/navigation';

  const BASE_URL = "http://localhost:8080/api";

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

  async function selectLevel(level: number) {
    await fetch(`${BASE_URL}/session/select/${level}`, {
      method: "POST"
    });

    goto("/game");
  }

  onMount(fetchSession);
</script>


<style>
  .container {
    text-align: center;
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
</style>

<div class="container">
  <div class="levels-box">
    <h1>History mode</h1>
    <a href="/menu">Go back to menu</a>

    {#if session}
      <ul>
        {#each session.stars as stars, index}
          <li>
            <button
              disabled={stars < 0}
              on:click={() => selectLevel(index)}
            >
              Level {index + 1}

              {#if stars >= 0}
                <span>
                  {Array(stars).fill("⭐").join("")}
                </span>
              {:else}
                🔒
              {/if}
            </button>
          </li>
        {/each}
      </ul>
    {/if}
  </div>
</div>
