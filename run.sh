#!/bin/bash
# Compiles and runs the IT Onboarding & Asset Tracker.
set -e

mkdir -p out data

echo "Compiling..."
javac -d out src/*.java

echo "Running..."
java -cp "out:lib/sqlite-jdbc.jar:lib/slf4j-api.jar:lib/slf4j-nop.jar" Main
