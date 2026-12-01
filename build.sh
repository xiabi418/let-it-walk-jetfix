#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
JAVAC="${JAVAC:-javac}"
JAR="${JAR:-jar}"
LIBS="libs/sponge-mixin.jar"
if [ ! -f "$LIBS" ]; then
  mkdir -p libs
  curl -fsSL -o "$LIBS" "https://repo1.maven.org/maven2/net/fabricmc/sponge-mixin/0.13.3+mixin.0.8.5/sponge-mixin-0.13.3+mixin.0.8.5.jar"
fi
rm -rf build
mkdir -p build/stubs build/classes
"$JAVAC" -proc:none -d build/stubs $(find stubs -name '*.java')
"$JAVAC" -proc:none -cp "build/stubs:$LIBS" -d build/classes $(find src/main/java -name '*.java')
cp -r src/main/resources/. build/classes/
mkdir -p dist
"$JAR" cf "dist/jetfix-1.0.0.jar" -C build/classes .
echo "built dist/jetfix-1.0.0.jar"
