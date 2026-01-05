<script>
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
  }
</script>

<style>
  .container {
    min-height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
    background: #f5f5f5;
    font-family: system-ui, sans-serif;
  }

  .login-box {
    background: white;
    padding: 2rem;
    border-radius: 8px;
    width: 100%;
    max-width: 360px;
    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
  }

  h1 {
    text-align: center;
    margin-bottom: 1.5rem;
  }

  input {
    width: 100%;
    padding: 0.75rem;
    margin-bottom: 1rem;
    border-radius: 4px;
    border: 1px solid #ccc;
    font-size: 1rem;
  }

  button {
    width: 100%;
    padding: 0.75rem;
    background: #4f46e5;
    color: white;
    border: none;
    border-radius: 4px;
    font-size: 1rem;
    cursor: pointer;
  }

  button:hover {
    background: #4338ca;
  }

  .error {
    color: #dc2626;
    margin-bottom: 1rem;
    text-align: center;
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
