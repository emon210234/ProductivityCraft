#!/bin/sh
# Builds dist/ProductivityCraft.jar with plain javac (JDK 11 or newer).
set -e
cd "$(dirname "$0")"

rm -rf build/script dist
mkdir -p build/script dist

# javac follows the imports from the login window, so every class the app uses gets compiled
javac -encoding UTF-8 --release 11 -sourcepath src -d build/script src/interfaceWindows/logInFrame.java

# Copy the icons and other resources next to the classes
(cd src && tar cf - --exclude='*.java' --exclude='*.form' .) | (cd build/script && tar xf -)

jar cfe dist/ProductivityCraft.jar interfaceWindows.logInFrame -C build/script .
echo "Built dist/ProductivityCraft.jar. Run it with: java -jar dist/ProductivityCraft.jar"
