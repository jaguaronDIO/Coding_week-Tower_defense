# Projet Coding Week

## Table des matières
1. [Introduction](#introduction)
2. [Membres du groupe](#membres-du-groupe)
3. [Description du projet](#description-du-projet)
4. [Prérequis](#prérequis)
5. [Installation](#installation)
6. [Exécution](#exécution)
7. [Tests](#tests)
8. [Documents](#documents-disponibles)

---

## Introduction

Bienvenue dans le projet **Coding Week**. Vous trouverez ici toutes les informations nécessaires pour comprendre, installer et exécuter le projet **Dungeon Manager**.

## Membres du groupe

- **Yovhann Balaj** - [yovhann.balaj@telecomnancy.eu](mailto:yovhann.balaj@telecomnancy.eu)
- **Nathan Blanpain** - [nathan.blanpain@telecomnancy.eu](mailto:nathan.blanpain@telecomnancy.eu)
- **Anne-Cécile Poisot** - [anne-cecile.poisot@telecomnancy.eu](mailto:anne-cecile.poisot@telecomnancy.eu)
- **Nathael Panel-Roques** - [nathael.panel-roques@telecomnancy.eu](mailto:nathael.panel-roques@telecomnancy.eu)

## Description du projet

- **Sujet :** Réaliser un jeu de type **Dungeon Manager / Tower Defense**.
- **Objectifs :** Protection d'objectifs stratégiques contre des vagues de héros par le placement de pièges, de murs et de tourelles. Gestion de l'économie, du pathfinding des unités et des combats en temps réel.
- **Technologies utilisées :** Java, Maven, SQLite (pour la persistance), JUnit 5, Svelte, Typescript.

## Prérequis

- **Java :** JDK 17 ou supérieur (`java -version`).
- **Maven :** Maven 3.8+ (`mvn -version`). Le wrapper `./mvnw` (Linux/macOS) ou `mvnw.cmd` (Windows) est également fourni.
- **Node.js / npm :** Node.js 20+ et npm (`node -v`, `npm -v`).
- **Système :** Compatible Windows, macOS et Linux.

### Dépendances

Toutes les dépendances Java (Lanterna pour le terminal, Spring Boot pour le web, SQLite JDBC pour la base) sont déclarées dans `pom.xml`. Maven les télécharge automatiquement : **il n'y a rien à installer manuellement**.

> Remarque : `springframework.boot.experimental.spring.thin.gradle.plugin` est un plugin Gradle expérimental qui n'a rien à voir avec ce projet. Ce projet utilise Maven et Spring Boot, déjà configurés dans le `pom.xml`.

## Installation

1. Clonez ce dépôt :
   ```bash
   git clone <url-du-depot>
   cd Coding_week-Tower_defense
   ```

2. Compilez le backend et installez les dépendances du frontend :
   ```bash
   mvn install
   cd src/main/frontend
   npm install
   cd ../../..
   ```

## Exécution

Toutes les commandes ci-dessous se lancent depuis la racine du projet.

### Application terminal (Dungeon Manager)

```
Dans un nouveau terminal
mvn clean compile exec:java -Dexec.mainClass="dungeon_manager.front.Termi" > log.txt 2>&1
```

### Application web (Dungeon Manager)

Le web est composé de deux parties : le backend Spring Boot (port `8080`) et le frontend Svelte (port `5173`).

**Option 1 — tout lancer avec le script fourni :**

```bash
bash src/main/start-dev.sh
```

Le script installe automatiquement les dépendances npm si nécessaire, puis démarre le backend et le frontend.

**Option 2 — lancer les deux serveurs dans deux terminaux :**

Terminal 1 (backend, depuis la racine) :
```bash
mvn spring-boot:run
```

Terminal 2 (frontend) :
```bash
cd src/main/frontend
npm install   # uniquement la première fois
npm run dev
```

Ouvrez ensuite [http://localhost:5173](http://localhost:5173) dans votre navigateur.

> ⚠️ Le frontend interroge le backend sur `http://localhost:8080/api` et le backend autorise uniquement l'origine `http://localhost:5173` (CORS). Gardez donc ces ports.

## Tests

Les tests unitaires (JUnit 5) se trouvent dans `src/main/test` (emplacement non standard, ils ne sont donc pas exécutés par `mvn test`). Ouvrez ce dossier dans IntelliJ IDEA et exécutez les classes de test.

## Documents disponibles
Vous retrouverez tous les documents de gestion de projet (Roadmap, règles, usage de l'IA) et le suivi quotidien dans le dossier `docs` :
- `RULES.MD` : Règles détaillées du jeu.
- `IA_USAGE.md` : Rapport sur l'utilisation des outils d'IA.
- `day1` à `day5` : Journaux de bord quotidiens.
- `Game.puml`