<script>
  import { onMount } from 'svelte';

  let getResponse = '';
  let postResponse = '';
  let postInput = 'Tada !';
  let postError = '';

  const BASE_URL = 'http://localhost:8080/api'; // Spring Boot backend

  // Test GET request
  async function testGet() {
    try {
      const res = await fetch(`${BASE_URL}/testGet`);
      getResponse = await res.text();
    } catch (err) {
      getResponse = 'Error fetching GET';
      console.error(err);
    }
  }

  // Test POST request
  async function testPost() {
    postError = '';
    postResponse = '';
    try {
      const res = await fetch(`${BASE_URL}/testPost`, {
        method: 'POST',
        headers: {
          'Content-Type': 'text/plain'
        },
        body: postInput
      });

      if (!res.ok) {
        throw new Error(`HTTP error ${res.status}`);
      }

      postResponse = await res.text();
    } catch (err) {
      postError = 'POST request failed: ';
      console.error(err);
    }
  }

  // Run GET on mount
  onMount(() => {
    testGet();
  });
</script>

<style>
  .container {
    padding: 2rem;
    font-family: 'Orbitron', sans-serif;
    color: #eee;
    background: #0a0519;
    min-height: 100vh;
  }

  .response {
    margin-top: 0.5rem;
    color: #7fffd4;
  }

  .error {
    margin-top: 0.5rem;
    color: #ff4d6d;
  }
</style>

<div class="container">
  <h1>GameController Test Page</h1>

  <section>
    <h2>GET /testGet</h2>
    <button on:click={testGet}>Test GET</button>
    {#if getResponse}
      <div class="response">{getResponse}</div>
    {/if}
  </section>

  <section style="margin-top:2rem;">
    <h2>POST /testPost</h2>
    <input type="text" bind:value={postInput} />
    <button on:click={testPost}>Test POST</button>
    {#if postResponse}
      <div class="response">{postResponse}</div>
    {/if}
    {#if postError}
      <div class="error">{postError}</div>
    {/if}
  </section>
</div>
