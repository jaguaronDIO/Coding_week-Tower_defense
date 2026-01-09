<script>
  import { goto } from "$app/navigation";
  import { onMount } from "svelte";
  let playerLvl = 0;
  
  const BASE_URL = "http://localhost:8080/api";
  function gotoTutorial(){
    goto("/tutorial")
  }
  function gotoselectLevel() {
    goto("/level_selection");
  }

  async function fetchPlayerLvl() {
    const res = await fetch(`${BASE_URL}/getPlayerLvl`);
    playerLvl = await res.json();
  }
  function disconnect() {
    goto("/");
  }
  
  onMount(fetchPlayerLvl);
</script>

<style>
  .menu-container {
    min-height: 100vh;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 2rem;
    gap: 1.5rem;
  }

  .user-info {
    text-align: center;
    font-size: 1.1rem;
    color: var(--text);
    margin-bottom: 2rem;
  }

  .menu-buttons {
    display: flex;
    flex-direction: column;
    gap: 1rem;
    width: 220px;
  }

</style>

<div class="menu-container">
  <h2>Welcome !</h2>
  <h2>Your current level is : {playerLvl+1}</h2>

  <div class="menu-buttons">
    <button on:click={gotoTutorial}>Tutorial </button>
    <button on:click={gotoselectLevel}>History Mode </button>
    <button on:click={disconnect}>Disconnect</button>
  </div>
</div>
