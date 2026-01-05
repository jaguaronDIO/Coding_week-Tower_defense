<script>
  // no script needed yet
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

  :global(body) {
    margin: 0;
    min-height: 100vh;
    background:
      radial-gradient(circle at top, rgba(127, 90, 240, 0.15), transparent 60%),
      radial-gradient(circle at bottom, rgba(45, 226, 230, 0.15), transparent 60%),
      var(--bg);
    font-family: 'Orbitron', system-ui, sans-serif;
    color: var(--text);
  }

  :global(*) {
    box-sizing: border-box;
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
</style>

<slot />
