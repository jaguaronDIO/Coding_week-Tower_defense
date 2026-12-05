#!/usr/bin/env bash
# Lance le backend Spring Boot et le frontend Svelte en mode développement.

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/../.." && pwd)"
FRONTEND_DIR="$SCRIPT_DIR/frontend"

# Utiliser le wrapper Maven s'il est disponible, sinon le mvn du système.
if [ -x "$PROJECT_ROOT/mvnw" ]; then
    MVN="$PROJECT_ROOT/mvnw"
else
    MVN="mvn"
fi

# Installer les dépendances du frontend au premier lancement.
if [ ! -d "$FRONTEND_DIR/node_modules" ]; then
    echo "Installation des dépendances frontend..."
    (cd "$FRONTEND_DIR" && npm install)
fi

echo "Démarrage du backend (http://localhost:8080)..."
(cd "$PROJECT_ROOT" && "$MVN" spring-boot:run) &
BACKEND_PID=$!

echo "Démarrage du frontend (http://localhost:5173)..."
(cd "$FRONTEND_DIR" && npm run dev) &
FRONTEND_PID=$!

cleanup() {
    kill "$BACKEND_PID" "$FRONTEND_PID" 2>/dev/null || true
    wait "$BACKEND_PID" "$FRONTEND_PID" 2>/dev/null || true
}
trap cleanup EXIT INT TERM

wait
