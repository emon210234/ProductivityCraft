@echo off
rem Builds dist\ProductivityCraft.jar with plain javac (JDK 11 or newer).
setlocal
cd /d "%~dp0"

if exist build\script rmdir /s /q build\script
if exist dist rmdir /s /q dist
mkdir build\script dist

rem javac follows the imports from the login window, so every class the app uses gets compiled
javac -encoding UTF-8 --release 11 -sourcepath src -d build\script src\interfaceWindows\logInFrame.java || exit /b 1

rem Copy the icons and other resources next to the classes
robocopy src build\script /s /xf *.java *.form >nul
if errorlevel 8 exit /b 1

jar cfe dist\ProductivityCraft.jar interfaceWindows.logInFrame -C build\script . || exit /b 1
echo Built dist\ProductivityCraft.jar. Run it with: java -jar dist\ProductivityCraft.jar
