package main;

import calculator.Calculator;
import input.InputHandler;
import java.util.Scanner;

/**
 * Main class - Entry point for the CLI Calculator Application
 * 
 * This class handles the main program flow and user interaction loop.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple CLI Calculator ===");
        System.out.println("Welcome to the Java Calculator!");
        System.out.println("Type 'help' for available operations or 'exit' to quit.");
        System.out.println();
        
        Scanner scanner = new Scanner(System.in);
        InputHandler inputHandler = new InputHandler(scanner);
        Calculator calculator = new Calculator();
        
        boolean running = true;
        
        while (running) {
            try {
                System.out.print("> ");
                String input = scanner.nextLine().trim();
                
                if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("quit")) {
                    running = false;
                    System.out.println("Thank you for using the calculator. Goodbye!");
                    continue;
                }
                
                if (input.equalsIgnoreCase("help")) {
                    printHelp();
                    continue;
                }
                
                if (input.equalsIgnoreCase("clear")) {
                    // Clear the screen (works on most terminals)
                    System.out.print("\033[2J\033[H");
                    continue;
                }
                
                if (input.isEmpty()) {
                    continue;
                }
                
                double result = inputHandler.processInput(input, calculator);
                System.out.println("Result: " + formatResult(result));
                
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
        
        scanner.close();
    }
    
    /**
     * Display help information to the user
     */
    private static void printHelp() {
        System.out.println("\n=== Calculator Help ===");
        System.out.println("Supported operations:");
        System.out.println("  Addition:       5 + 3  or  add 5 3");
        System.out.println("  Subtraction:    5 - 3  or  sub 5 3");
        System.out.println("  Multiplication: 5 * 3  or  mul 5 3");
        System.out.println("  Division:       5 / 3  or  div 5 3");
        System.out.println("  Power:          5 ^ 3  or  pow 5 3");
        System.out.println("  Square Root:    sqrt 25");
        System.out.println();
        System.out.println("Special commands:");
        System.out.println("  help  - Show this help message");
        System.out.println("  clear - Clear the screen");
        System.out.println("  exit  - Exit the calculator");
        System.out.println();
    }
    
    /**
     * Format the result for display
     */
    private static String formatResult(double result) {
        if (result == (long) result) {
            return String.format("%.0f", result);
        } else {
            return String.format("%.6g", result);
        }
    }
}