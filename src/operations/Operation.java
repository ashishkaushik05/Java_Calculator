package operations;

/**
 * Operation enum - Defines all supported mathematical operations
 * 
 * This enum contains all the operations that the calculator can perform.
 */
public enum Operation {
    ADD("+", "addition", 2),
    SUBTRACT("-", "subtraction", 2),
    MULTIPLY("*", "multiplication", 2),
    DIVIDE("/", "division", 2),
    POWER("^", "power", 2),
    SQUARE_ROOT("sqrt", "square root", 1);
    
    private final String symbol;
    private final String description;
    private final int operandCount;
    
    /**
     * Constructor for Operation enum
     */
    Operation(String symbol, String description, int operandCount) {
        this.symbol = symbol;
        this.description = description;
        this.operandCount = operandCount;
    }
    
    /**
     * Get the symbol representation of the operation
     */
    public String getSymbol() {
        return symbol;
    }
    
    /**
     * Get the description of the operation
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Get the number of operands required for this operation
     */
    public int getOperandCount() {
        return operandCount;
    }
    
    /**
     * Parse operation from string symbol
     */
    public static Operation fromSymbol(String symbol) {
        for (Operation op : values()) {
            if (op.symbol.equalsIgnoreCase(symbol)) {
                return op;
            }
        }
        throw new IllegalArgumentException("Unknown operation symbol: " + symbol);
    }
    
    /**
     * Parse operation from command word
     */
    public static Operation fromCommand(String command) {
        switch (command.toLowerCase()) {
            case "add":
            case "+":
                return ADD;
            case "sub":
            case "subtract":
            case "-":
                return SUBTRACT;
            case "mul":
            case "multiply":
            case "*":
                return MULTIPLY;
            case "div":
            case "divide":
            case "/":
                return DIVIDE;
            case "pow":
            case "power":
            case "^":
                return POWER;
            case "sqrt":
            case "squareroot":
                return SQUARE_ROOT;
            default:
                throw new IllegalArgumentException("Unknown operation: " + command);
        }
    }
}