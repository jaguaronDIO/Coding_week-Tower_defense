<script>
  import { goto } from '$app/navigation';
</script>

<style>
  .container {
    text-align: center;
    min-height: 100vh;
    padding: 3rem 2rem;
    display: flex;
    justify-content: center;
    color: var(--text);
  }

  .tutorial-box {
    max-width: 900px;
    width: 100%;
    background: linear-gradient(180deg, rgba(20, 10, 40, 0.9), rgba(10, 5, 25, 0.9));
    border-radius: 14px;
    padding: 3rem 2.5rem;
    position: relative;
    box-shadow:
      0 0 25px rgba(127, 90, 240, 0.4),
      inset 0 0 30px rgba(45, 226, 230, 0.1);
    border: 1px solid rgba(127, 90, 240, 0.4);
  }

  .tutorial-box::before {
    content: '';
    position: absolute;
    inset: -2px;
    border-radius: 16px;
    background: linear-gradient(120deg, var(--neon-pink), var(--neon-cyan), var(--neon-purple));
    opacity: 0.5;
    z-index: -1;
    filter: blur(14px);
  }

  .quote {
    margin: 2rem 0;
    padding: 1.5rem;
    text-align: center;
    font-style: italic;
    color: var(--neon-pink);
    border-left: 4px solid var(--neon-pink);
    background: rgba(255, 47, 220, 0.05);
    text-shadow: 0 0 8px rgba(255, 47, 220, 0.6);
  }

  .footer-actions {
    margin-top: 3rem;
    display: flex;
    justify-content: center;
  }
</style>

<div class="container">
  <div class="tutorial-box">
    <h1>Tutorial</h1>

    <h2>Introduction</h2>
    <p>
      Le <strong>Tower Defense</strong> est un genre de jeu très répandu, et vous avez
      sûrement déjà joué à des classiques comme <em>Kingdom Rush</em>, <em>Orcs Must Die</em>
      ou encore <em>Bloons TD</em>.
    </p>
    <p>
      C’est maintenant à notre tour de vous présenter notre tout nouveau jeu de ce genre :
      <strong>[Nom du jeu – en cours de développement]</strong>.
    </p>
    <p>
      Plongé dans un univers <strong>cyberpunk</strong>, vous incarnez un puissant dirigeant
      de mégacorpo. Votre mission : protéger vos laboratoires technologiques de concurrents
      prêts à tout pour mettre la main sur les secrets des anciennes technologies, perdues
      dans les profondeurs du vieil Internet.
    </p>
    <p>
      Placez murs, tourelles et pièges pour repousser les assauts ennemis, allant de la brute
      des bas-fonds aux armes biomécaniques dernier cri. Récupérez leur technologie pour faire
      progresser votre arsenal.
    </p>

    <div class="quote">
      « Personne ne prendra ce qui vous appartient. »
    </div>

    <h2>Gameplay</h2>
    <p>
      Le jeu est divisé en deux phases distinctes : une phase de préparation et une phase de raid.
    </p>

    <h3>Phase de préparation</h3>
    <ul>
      <li>Placement de murs, tourelles et pièges en utilisant votre argent</li>
      <li>Prévisualisation du chemin des ennemis (mise à jour lors de la pose des murs)</li>
      <li>Prévisualisation de la prochaine vague (nombre et type d’ennemis)</li>
      <li>Les tourelles se placent uniquement sur les murs</li>
      <li>Équipement de technologies spéciales (à venir)</li>
    </ul>

    <h3>Phase de raid</h3>
    <ul>
      <li>Aucun placement de nouvelles structures</li>
      <li>Les ennemis se déplacent de leur point d’apparition vers l’objectif</li>
      <li>Deux heuristiques : chemin le plus rapide ou le moins dangereux</li>
      <li>Arrivée sur l’objectif = dégâts infligés</li>
      <li>Les ennemis rapportent de l’argent à leur mort</li>
      <li>Combats en 1v1 entre alliés et ennemis</li>
      <li>Fin de raid : récompenses</li>
    </ul>

    <h2>Boucle de gameplay</h2>
    <p><strong>Temps de préparation</strong> (illimité pour le premier, puis limité)</p>
    <ul>
      <li>Construction et optimisation des défenses</li>
      <li>Analyse du chemin et de la vague à venir</li>
    </ul>

    <p><strong>Raid</strong></p>
    <ul>
      <li>Vagues d’ennemis découpées en sous-groupes</li>
      <li>Respawn des alliés en fin de vague</li>
      <li>Gestion des ressources en temps réel</li>
    </ul>

    <h2>Autres informations</h2>

    <h3>Trivia</h3>
    <ul>
      <li>(0,0) correspond au coin en haut à gauche de la carte</li>
    </ul>

    <h3>Boutique</h3>
    <ul>
      <li>Objets accessibles selon le niveau maximal atteint</li>
      <li>Système rétroactif</li>
      <li>Une seule monnaie</li>
    </ul>

    <div class="footer-actions">
      <button on:click={() => goto('/menu')}>Retour au menu</button>
    </div>
  </div>
</div>
