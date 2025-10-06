#!/bin/bash

# Simple CLI Calculator Build Script

echo "=== Building Simple CLI Calculator ==="

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
echo "Compiling Java files..."
make compile

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    echo "To run the calculator, execute:"
    echo "java -cp bin main.Main"
    echo ""
else
    echo "❌ Compilation failed!"
    exit 1
fi