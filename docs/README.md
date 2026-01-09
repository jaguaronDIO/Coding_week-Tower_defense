# Projet PPII - Semestre S6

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

Bienvenue dans le projet **PPII - Semestre S6**. Ce projet est réalisé dans le cadre de l'unité PPII du semestre 6. Vous trouverez ici toutes les informations nécessaires pour comprendre, installer et exécuter le projet **Dungeon Manager**.

## Membres du groupe

- **Yovhann Balaj** - [yovhann.balaj@telecomnancy.eu](mailto:yovhann.balaj@telecomnancy.eu)
- **Nathan Blanpain** - [nathan.blanpain@telecomnancy.eu](mailto:nathan.blanpain@telecomnancy.eu)
- **Anne-Cécile Poisot** - [anne-cecile.poisot@telecomnancy.eu](mailto:anne-cecile.poisot@telecomnancy.eu)
- **Nathael Panel-Roques** - [nathael.panel-roques@telecomnancy.eu](mailto:nathael.panel-roques@telecomnancy.eu)

## Description du projet

- **Sujet :** Réaliser un jeu de type **Dungeon Manager / Tower Defense**.
- **Objectifs :** Protection d'objectifs stratégiques contre des vagues de héros par le placement de pièges, de murs et de tourelles. Gestion de l'économie, du pathfinding des unités et des combats en temps réel.
- **Technologies utilisées :** Java, Maven, SQLite (pour la persistance), JUnit 5.

## Prérequis

- **Langage :** Java (JDK 17 ou supérieur recommandé)
- **Outil de gestion :** Maven (fourni via le wrapper `mvnw`)
- **Système :** Compatible Windows, macOS et Linux.

### Terminal : 

   package googlecode.lanterna
   
### Web :

   Springframe.boot : installer depuis maven : springframework.boot.experimental.spring.thin.gradle.plugin

### Bdd :

- **Langage :** SQL
   ```bash
   npm install sqlite3
   ```
   Sqlite3 jdbc : https://github.com/xerial/sqlite-jdbc/releases


## Installation

1. Clonez ce dépôt :
   ```bash
   git clone <url-du-depot>
   cd grp10
   ```

2. Compilez le projet à l'aide du wrapper Maven :
   ```bash
   ./mvn clean install
   ```

## Exécution

1. Pour lancer l'application (Dungeon Manager) terminal :
   ```
   Executer Termi.java
   ```
   
Pour lancer l'application (Dungeon Manager) web :
   ```
   Executer src/main/java/dungeon_manager/back/LaunchGame.java
   Executer bash src/main/start-dev.sh
   ```

2. Profitez du jeu !

## Tests

Pour exécuter la suite de tests unitaires (JUnit 5) et vérifier le bon fonctionnement de la logique du jeu (combat, mouvement, boutique) :
   Executer le dossier tests avec intelliji

## Documents disponibles
Vous retrouverez tous les documents de gestion de projet (Roadmap, règles, usage de l'IA) et le suivi quotidien dans le dossier `docs` :
- `RULES.MD` : Règles détaillées du jeu.
- `IA_USAGE.md` : Rapport sur l'utilisation des outils d'IA.
- `day1` à `day5` : Journaux de bord quotidiens.