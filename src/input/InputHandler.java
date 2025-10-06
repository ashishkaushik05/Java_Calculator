package input;

import calculator.Calculator;
import operations.Operation;
import utils.NumberParser;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * InputHandler class - Handles user input parsing and validation
 * 
 * This class is responsible for parsing user input, validating it,
 * and converting it into calculator operations.
 */
public class InputHandler {
    private final Scanner scanner;
    private static final Pattern EXPRESSION_PATTERN = 
        Pattern.compile("^\\s*(-?\\d+(?:\\.\\d+)?)\\s*([+\\-*/^])\\s*(-?\\d+(?:\\.\\d+)?)\\s*$");
    
    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }
    
    /**
     * Process user input and return calculation result
     */
    public double processInput(String input, Calculator calculator) {
        input = input.trim();
        
        // Try to parse as mathematical expression (e.g., "5 + 3")
        Matcher matcher = EXPRESSION_PATTERN.matcher(input);
        if (matcher.matches()) {
            return processExpression(matcher, calculator);
        }
        
        // Try to parse as command format (e.g., "add 5 3" or "sqrt 25")
        return processCommand(input, calculator);
    }
    
    /**
     * Process mathematical expression format (e.g., "5 + 3")
     */
    private double processExpression(Matcher matcher, Calculator calculator) {
        double operand1 = NumberParser.parseDouble(matcher.group(1));
        String operatorSymbol = matcher.group(2);
        double operand2 = NumberParser.parseDouble(matcher.group(3));
        
        Operation operation = Operation.fromSymbol(operatorSymbol);
        return calculator.calculate(operation, operand1, operand2);
    }
    
    /**
     * Process command format (e.g., "add 5 3", "sqrt 25")
     */
    private double processCommand(String input, Calculator calculator) {
        String[] parts = input.split("\\s+");
        
        if (parts.length < 2) {
            throw new IllegalArgumentException("Invalid input format. Type 'help' for usage instructions.");
        }
        
        String command = parts[0];
        Operation operation = Operation.fromCommand(command);
        
        if (operation.getOperandCount() == 1) {
            // Single operand operation (e.g., sqrt)
            if (parts.length != 2) {
                throw new IllegalArgumentException("Operation '" + command + "' requires exactly 1 operand");
            }
            double operand = NumberParser.parseDouble(parts[1]);
            return calculator.calculate(operation, operand);
        } else if (operation.getOperandCount() == 2) {
            // Two operand operation (e.g., add, multiply)
            if (parts.length != 3) {
                throw new IllegalArgumentException("Operation '" + command + "' requires exactly 2 operands");
            }
            double operand1 = NumberParser.parseDouble(parts[1]);
            double operand2 = NumberParser.parseDouble(parts[2]);
            return calculator.calculate(operation, operand1, operand2);
        } else {
            throw new UnsupportedOperationException("Unsupported operand count: " + operation.getOperandCount());
        }
    }
    
    /**
     * Get a number input from the user with validation
     */
    public double getNumberInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            
            try {
                return NumberParser.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter a valid number.");
            }
        }
    }
}