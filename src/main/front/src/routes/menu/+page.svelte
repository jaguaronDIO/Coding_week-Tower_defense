<script>
  import { goto } from "$app/navigation";


  // Mock user data; in real app, fetch from server or store
  let user = {
    name: 'Player1',
    level: 5
  };

  function gotoTutorial(){
    goto("/tutorial")
  }
  function gotoselectLevel() {
    goto("/level_selection");
  }

  function sandboxGame(){
    alert("sandbox game lauched");
  }

  function endlessGame(){
    alert("endless game lauched");
  }

  function manageAccount() {
    goto("/manage_account");
  }
  function disconnect() {
    goto("/");
  }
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
  <h2>Welcome, {user.name}!</h2>
  <div class="user-info">Level: {user.level}</div>

  <div class="menu-buttons">
    <button on:click={gotoTutorial}>Tutorial </button>
    <button on:click={gotoselectLevel}>History Mode </button>
    <button on:click={sandboxGame}>Sandbox Mode </button>
    <button on:click={endlessGame}>Endless Mode </button>
    <button on:click={manageAccount}>Manage Account</button>
    <button on:click={disconnect}>Disconnect</button>
  </div>
</div>
