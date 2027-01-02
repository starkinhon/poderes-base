#!/bin/bash
# Refaz o Java dos golpes do Souls: End a partir das prévias.
# uso: gera.sh <pasta com cla/s van/s ...> <pasta dos perfis (perfil.js)> [personagens]      (precisa de node e do pacote typescript em TS)
set -e
aqui=$(cd "$(dirname "$0")" && pwd); raiz=$(cd "$aqui/../.." && pwd); tmp=$(mktemp -d)
javac -nowarn -d "$tmp" "$raiz"/src/main/java/com/starkinhon/poderes/teatro/*.java
java -cp "$tmp" "$aqui/Assina.java" > "$tmp/assina.json" 2>/dev/null
for c in ${3:-cla van mes tra dama fim}; do
  (cd "$aqui" && node compila.js "$1/$c/s" "$2/$c.json" "$tmp/assina.json" com.starkinhon.soulsend.gerado.$c "$raiz/souls-end/src/main/java/com/starkinhon/soulsend/gerado/$c") &
done; wait; rm -rf "$tmp"
