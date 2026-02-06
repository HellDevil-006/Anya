@echo off
echo Compiling Anya System...
javac -d . student/*.java bank/*.java library/*.java online_shopping/*.java employee/*.java Main.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)

echo Starting Anya System...
java Main
pause
