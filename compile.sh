#!/bin/bash
# Compilation script for Calendar Application (Linux/Mac)

echo "Compiling Calendar Application..."
cd src
javac *.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    cd ..
else
    echo "✗ Compilation failed!"
    cd ..
    exit 1
fi

