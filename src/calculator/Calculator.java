package calculator;

import operations.Operation;

/**
 * Calculator class - Contains the core calculation logic
 * 
 * This class performs mathematical operations and maintains calculation state.
 */
public class Calculator {
    
    /**
     * Performs addition operation
     */
    public double add(double a, double b) {
        return a + b;
    }
    
    /**
     * Performs subtraction operation
     */
    public double subtract(double a, double b) {
        return a - b;
    }
    
    /**
     * Performs multiplication operation
     */
    public double multiply(double a, double b) {
        return a * b;
    }
    
    /**
     * Performs division operation
     * @throws ArithmeticException if attempting to divide by zero
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }
    
    /**
     * Performs power operation (a^b)
     */
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
    
    /**
     * Performs square root operation
     * @throws ArithmeticException if attempting square root of negative number
     */
    public double squareRoot(double value) {
        if (value < 0) {
            throw new ArithmeticException("Square root of negative number is not supported");
        }
        return Math.sqrt(value);
    }
    
    /**
     * Performs calculation based on operation type
     */
    public double calculate(Operation operation, double a, double b) {
        switch (operation) {
            case ADD:
                return add(a, b);
            case SUBTRACT:
                return subtract(a, b);
            case MULTIPLY:
                return multiply(a, b);
            case DIVIDE:
                return divide(a, b);
            case POWER:
                return power(a, b);
            default:
                throw new UnsupportedOperationException("Operation not supported: " + operation);
        }
    }
    
    /**
     * Performs single operand calculation
     */
    public double calculate(Operation operation, double value) {
        switch (operation) {
            case SQUARE_ROOT:
                return squareRoot(value);
            default:
                throw new UnsupportedOperationException("Single operand operation not supported: " + operation);
        }
    }
}