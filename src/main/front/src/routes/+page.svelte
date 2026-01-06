<script>
  import { goto } from "$app/navigation";

  let name = "";
  let password = "";
  let error = "";

  function handleLogin() {
    error = "";

    if (!name || !password) {
      error = "Please enter both name and password.";
      return;
    }

    // Placeholder logic
    console.log("Logging in with:", { name, password });
    alert("Login successful (demo)");
    goto('/menu')
  }
</script>

<style>

  .container {
    text-align: center;
    min-height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
    background:
      radial-gradient(circle at top, rgba(127, 90, 240, 0.15), transparent 60%),
      radial-gradient(circle at bottom, rgba(45, 226, 230, 0.15), transparent 60%),
      var(--bg);
    font-family: 'Orbitron', system-ui, sans-serif;
    color: var(--text);
  }

  .login-box {
    position: relative;
    background: linear-gradient(180deg, rgba(20, 10, 40, 0.9), rgba(10, 5, 25, 0.9));
    padding: 2.5rem 2rem;
    border-radius: 12px;
    width: 100%;
    max-width: 380px;
    box-shadow:
      0 0 20px rgba(127, 90, 240, 0.4),
      inset 0 0 30px rgba(45, 226, 230, 0.1);
    border: 1px solid rgba(127, 90, 240, 0.4);
  }

  .login-box::before {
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
</style>

<div class="container">
  <div class="login-box">
    <h1>Login</h1>

    {#if error}
      <div class="error">{error}</div>
    {/if}

    <input
      type="name"
      placeholder="name"
      bind:value={name}
    />

    <input
      type="password"
      placeholder="Password"
      bind:value={password}
    />

    <button on:click={handleLogin}>Sign In</button>
    <a href="/create_account">Create account</a>
  </div>
</div>
