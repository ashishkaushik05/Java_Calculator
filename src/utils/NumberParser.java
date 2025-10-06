package utils;

/**
 * NumberParser utility class - Provides number parsing and validation utilities
 * 
 * This class contains helper methods for parsing and validating numeric input.
 */
public class NumberParser {
    
    /**
     * Parse a string to double with enhanced error handling
     * 
     * @param input The string to parse
     * @return The parsed double value
     * @throws NumberFormatException if the input is not a valid number
     */
    public static double parseDouble(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new NumberFormatException("Input cannot be null or empty");
        }
        
        String trimmed = input.trim();
        
        try {
            return Double.parseDouble(trimmed);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Invalid number format: '" + input + "'");
        }
    }
    
    /**
     * Parse a string to integer with enhanced error handling
     * 
     * @param input The string to parse
     * @return The parsed integer value
     * @throws NumberFormatException if the input is not a valid integer
     */
    public static int parseInt(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new NumberFormatException("Input cannot be null or empty");
        }
        
        String trimmed = input.trim();
        
        try {
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Invalid integer format: '" + input + "'");
        }
    }
    
    /**
     * Check if a string represents a valid double
     * 
     * @param input The string to check
     * @return true if the string is a valid double, false otherwise
     */
    public static boolean isValidDouble(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        
        try {
            Double.parseDouble(input.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Check if a string represents a valid integer
     * 
     * @param input The string to check
     * @return true if the string is a valid integer, false otherwise
     */
    public static boolean isValidInteger(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        
        try {
            Integer.parseInt(input.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Format a double for display, removing unnecessary decimal places
     * 
     * @param value The double value to format
     * @return Formatted string representation
     */
    public static String formatDouble(double value) {
        if (value == (long) value) {
            return String.format("%.0f", value);
        } else {
            return String.format("%.6g", value);
        }
    }
}