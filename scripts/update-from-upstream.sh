#!/usr/bin/env bash
# Trae los cambios de la app original (dylenq/paraband) a nuestra copia en español.
# Uso: ./scripts/update-from-upstream.sh
set -euo pipefail

UPSTREAM_URL="https://github.com/dylenq/paraband.git"
BRANCH="update/upstream-$(date +%Y%m%d-%H%M)"

if ! git remote get-url upstream >/dev/null 2>&1; then
  echo "Añadiendo remoto upstream -> $UPSTREAM_URL"
  git remote add upstream "$UPSTREAM_URL"
fi

echo "Descargando cambios de la original..."
git fetch upstream --tags

echo "Creando rama $BRANCH"
git checkout -b "$BRANCH"

echo "Fusionando upstream/main..."
if git merge upstream/main; then
  echo "Merge limpio."
else
  echo
  echo "Hay conflictos. Resuélvelos y luego:"
  echo "  git add -A && git commit"
  echo
  echo "Conflictos probables:"
  echo "  - app/src/main/res/values/strings.xml"
  echo "  - app/src/main/res/values-es/strings.xml"
  echo "  - archivos Kotlin donde se extrajeron textos a recursos"
  exit 1
fi

echo
echo "Cambios que trae la original:"
git log --oneline HEAD~1..upstream/main | head -30 || true
echo
echo "Revisa qué conservar y compila:"
echo "  ./gradlew :app:assembleDebug -PeqAppIdSuffix=.es"
