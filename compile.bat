@echo off
REM Compilation script for Calendar Application (Windows)

echo Compiling Calendar Application...
cd src
javac *.java

if %ERRORLEVEL% EQU 0 (
    echo ✓ Compilation successful!
    cd ..
) else (
    echo ✗ Compilation failed!
    cd ..
    exit /b 1
)

