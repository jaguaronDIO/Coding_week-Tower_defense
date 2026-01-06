<script>
  import { goto } from '$app/navigation';

  // Mock current user info; replace with real data from server
  let user = {
    name: 'Player1',
    password: 'a'
  };

  let newName = user.name;
  let currentPassword = '';
  let newPassword = '';
  let confirmPassword = '';
  let error = '';

  function handleUpdate() {
    error = '';

    if (!newName || !currentPassword || !newPassword || !confirmPassword) {
      error = 'Please fill all fields.';
      return;
    }

    if (currentPassword !== user.password) {
      error = 'Current password is incorrect.';
      return;
    }

    if (newPassword !== confirmPassword) {
      error = 'New passwords do not match.';
      return;
    }

    // Placeholder update logic
    console.log('Updating account:', { newName, newPassword });
    alert('Account updated successfully (demo)');

    // Update local mock user
    user.name = newName;
    user.password = newPassword;
    currentPassword = '';
    newPassword = '';
    confirmPassword = '';
    goto("/menu")
  }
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

  .account-box {
    position: relative;
    background: linear-gradient(180deg, rgba(20, 10, 40, 0.9), rgba(10, 5, 25, 0.9));
    padding: 2.5rem 2rem;
    border-radius: 12px;
    width: 100%;
    max-width: 400px;
    box-shadow:
      0 0 20px rgba(127, 90, 240, 0.4),
      inset 0 0 30px rgba(45, 226, 230, 0.1);
    border: 1px solid rgba(127, 90, 240, 0.4);
  }

  .account-box::before {
    content: '';
    position: absolute;
    inset: -2px;
    border-radius: 14px;
    background: linear-gradient(120deg, var(--neon-pink), var(--neon-cyan), var(--neon-purple));
    opacity: 0.6;
    z-index: -1;
    filter: blur(12px);
  }

  .error {
    color: var(--error);
    margin-bottom: 1rem;
    text-align: center;
    font-size: 0.85rem;
    text-shadow: 0 0 6px rgba(255, 77, 109, 0.8);
  }

  .account-box input {
    width: 100%;
    padding: 0.8rem 0.75rem;
    margin-bottom: 1rem;
    border-radius: 6px;
    border: 1px solid rgba(127, 90, 240, 0.6);
    background: rgba(5, 1, 13, 0.8);
    color: var(--text);
    font-size: 0.95rem;
    outline: none;
  }

  .account-box input::placeholder {
    color: rgba(234, 234, 255, 0.5);
  }

  .account-box input:focus {
    border-color: var(--neon-cyan);
    box-shadow: 0 0 10px rgba(45, 226, 230, 0.7);
  }
</style>

<div class="container">
  <div class="account-box">
    <h1>Manage Account</h1>

    {#if error}
      <div class="error">{error}</div>
    {/if}

    <input type="text" placeholder="New Name" bind:value={newName} />
    <input type="password" placeholder="Current Password" bind:value={currentPassword} />
    <input type="password" placeholder="New Password" bind:value={newPassword} />
    <input type="password" placeholder="Confirm New Password" bind:value={confirmPassword} />

    <button on:click={handleUpdate}>Update Account</button>
    <a href="/menu"> Go back to menu </a>
  </div>
</div>
