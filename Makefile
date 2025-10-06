# Makefile for Simple CLI Calculator
# Usage: make compile, make run, make clean

# Variables
SRC_DIR = src
BIN_DIR = bin
MAIN_CLASS = main.Main

# Java source files
JAVA_FILES = $(SRC_DIR)/main/Main.java \
             $(SRC_DIR)/calculator/Calculator.java \
             $(SRC_DIR)/input/InputHandler.java \
             $(SRC_DIR)/operations/Operation.java \
             $(SRC_DIR)/utils/NumberParser.java \
             $(SRC_DIR)/utils/StringUtils.java

# Default target
all: compile

# Create bin directory
$(BIN_DIR):
	mkdir -p $(BIN_DIR)

# Compile Java files
compile: $(BIN_DIR)
	@echo "Compiling Java files..."
	javac -cp $(SRC_DIR) -d $(BIN_DIR) $(JAVA_FILES)
	@echo "✅ Compilation successful!"

# Run the application
run: compile
	@echo "Starting Simple CLI Calculator..."
	java -cp $(BIN_DIR) $(MAIN_CLASS)

# Clean compiled files
clean:
	@echo "Cleaning compiled files..."
	rm -rf $(BIN_DIR)
	@echo "✅ Clean complete!"

# Test with sample inputs
test: compile
	@echo "Running automated tests..."
	echo -e "5 + 3\n10 * 2\nsqrt 16\npow 2 8\n15 / 3\nexit" | java -cp $(BIN_DIR) $(MAIN_CLASS)

# Help target
help:
	@echo "Available targets:"
	@echo "  compile - Compile all Java files"
	@echo "  run     - Compile and run the calculator"
	@echo "  test    - Run automated tests"
	@echo "  clean   - Remove compiled files"
	@echo "  help    - Show this help message"

.PHONY: all compile run clean test help