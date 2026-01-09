<script lang="ts">
  import { goto } from '$app/navigation';
  let username = '';
  let password = '';
  let confirmPassword = '';
  let error = '';
  let loading = false;

async function handleSignup() {
    loading = true;
    error = null;

    try {
      // appel API
      const response = await fetch('/api/create_account', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
      });


      if (!response.ok) {
        const text = await response.text();
        console.error(text);
        throw new Error(`HTTP error ${response.status}`);
      }

      //const data = await response.json();

      // Redirection après connexion
      // Placeholder logic
      console.log("Sign up with :", { username, password });
      alert("Login successful (demo)");
      goto('/menu')
      } catch (err) {
        error = (err as Error).message;
      } finally {
        loading = false;
      }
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

  .signup-box {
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

  .signup-box::before {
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

  .signup-box input {
    width: 100%;
    padding: 0.8rem 0.75rem;
    margin-bottom: 1.2rem;
    border-radius: 6px;
    border: 1px solid rgba(127, 90, 240, 0.6);
    background: rgba(5, 1, 13, 0.8);
    color: var(--text);
    font-size: 0.95rem;
    outline: none;
  }

  .signup-box input::placeholder {
    color: rgba(234, 234, 255, 0.5);
  }

  .signup-box input:focus {
    border-color: var(--neon-cyan);
    box-shadow: 0 0 10px rgba(45, 226, 230, 0.7);
  }
</style>

<div class="container">
  <div class="signup-box">
    <h1>Create Account</h1>

    {#if error}
      <div class="error">{error}</div>
    {/if}

    <input type="text" placeholder="Name" bind:value={username} />
    <input type="password" placeholder="Password" bind:value={password} />
    <input type="password" placeholder="Confirm Password" bind:value={confirmPassword} />

    <button on:click={handleSignup}>Sign Up</button>
    <a href="/">I already have an account</a>
  </div>
</div>
