@echo off
echo Kompilacja i uruchomienie testow JUnit
echo ========================================

cd /d "%~dp0"

if not exist "bin" mkdir bin

echo [1/3] Kompilacja klas glownych...
javac -d bin src/main/java/com/calculator/*.java src/main/java/com/bank/*.java

if %ERRORLEVEL% NEQ 0 (
    echo BLAD: Kompilacja klas glownych nie powiodla sie
    pause
    exit /b 1
)

echo [2/3] Kompilacja testow...
javac -cp "lib/*;bin" -d bin src/test/java/com/calculator/*.java src/test/java/com/bank/*.java

if %ERRORLEVEL% NEQ 0 (
    echo BLAD: Kompilacja testow nie powiodla sie
    pause
    exit /b 1
)

echo [3/3] Uruchamianie testow...
echo.
java -jar lib/junit-platform-console-standalone-1.9.3.jar --class-path bin --scan-class-path

echo.
echo ========================================
pause
