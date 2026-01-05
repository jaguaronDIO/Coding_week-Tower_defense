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
  :root {
    --bg: #05010d;
    --neon-pink: #ff2fdc;
    --neon-cyan: #2de2e6;
    --neon-purple: #7f5af0;
    --text: #eaeaff;
    --error: #ff4d6d;
  }

  .container {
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

  h1 {
    text-align: center;
    margin-bottom: 2rem;
    font-size: 1.6rem;
    letter-spacing: 0.15em;
    color: var(--neon-cyan);
    text-shadow: 0 0 10px rgba(45, 226, 230, 0.8);
  }

  input {
    width: 100%;
    padding: 0.8rem 0.75rem;
    margin-bottom: 1.2rem;
    border-radius: 6px;
    border: 1px solid rgba(127, 90, 240, 0.6);
    background: rgba(5, 1, 13, 0.8);
    color: var(--text);
    font-size: 0.95rem;
    outline: none;
    transition: box-shadow 0.2s, border-color 0.2s;
  }

  input::placeholder {
    color: rgba(234, 234, 255, 0.5);
  }

  input:focus {
    border-color: var(--neon-cyan);
    box-shadow: 0 0 10px rgba(45, 226, 230, 0.7);
  }

  button {
    width: 100%;
    padding: 0.9rem;
    margin-top: 0.5rem;
    background: linear-gradient(90deg, var(--neon-pink), var(--neon-purple));
    color: #fff;
    border: none;
    border-radius: 6px;
    font-size: 0.95rem;
    letter-spacing: 0.12em;
    text-transform: uppercase;
    cursor: pointer;
    box-shadow:
      0 0 15px rgba(255, 47, 220, 0.6),
      0 0 30px rgba(127, 90, 240, 0.4);
    transition: transform 0.15s, box-shadow 0.15s;
  }

  button:hover {
    transform: translateY(-1px);
    box-shadow:
      0 0 20px rgba(255, 47, 220, 0.9),
      0 0 40px rgba(127, 90, 240, 0.6);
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
  </div>
</div>
