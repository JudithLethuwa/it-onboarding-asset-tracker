@echo off
REM Compiles and runs the IT Onboarding & Asset Tracker.
if not exist out mkdir out
if not exist data mkdir data

echo Compiling...
javac -d out src\*.java

echo Running...
java -cp "out;lib\sqlite-jdbc.jar;lib\slf4j-api.jar;lib\slf4j-nop.jar" Main
