package utils;

/**
 * StringUtils utility class - Provides string manipulation utilities
 * 
 * This class contains helper methods for common string operations.
 */
public class StringUtils {
    
    /**
     * Check if a string is null or empty
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    /**
     * Check if a string is not null and not empty
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }
    
    /**
     * Safely trim a string, returning empty string if null
     */
    public static String safeTrim(String str) {
        return str == null ? "" : str.trim();
    }
    
    /**
     * Repeat a character n times
     */
    public static String repeat(char ch, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(ch);
        }
        return sb.toString();
    }
    
    /**
     * Center text within a given width
     */
    public static String center(String text, int width) {
        if (text.length() >= width) {
            return text;
        }
        
        int padding = width - text.length();
        int leftPadding = padding / 2;
        int rightPadding = padding - leftPadding;
        
        return repeat(' ', leftPadding) + text + repeat(' ', rightPadding);
    }
}