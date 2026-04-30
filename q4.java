import java.util.Scanner;

public class q4 {
    
    public static void generateNullPointerException(String text) {
        String nullText = null;
        
        try {
            int length = nullText.length();
            System.out.println("Length: " + length);
        } catch (NullPointerException e) {
            System.out.println("Exception caught: " + e.getClass().getName());
            System.out.println("Message: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void demonstrateNullPointerException() {
        String text = null;
        
        try {
            int length = text.length();
            System.out.println("Length: " + length);
        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught!");
            System.out.println("Exception type: " + e.getClass().getName());
            System.out.println("Message: " + e.getMessage());
            System.out.println("Stack trace:");
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Q4: NullPointerException Demonstration ===\n");
        
        System.out.println("--- Example 1: Direct NullPointerException ---");
        generateNullPointerException("");
        
        System.out.println("\n--- Example 2: Handling NullPointerException ---");
        demonstrateNullPointerException();
        
        System.out.println("\n--- Example 3: User-triggered NullPointerException ---");
        System.out.println("Enter a string (leave empty for null):");
        String userInput = scanner.nextLine();
        
        try {
            if (userInput.isEmpty()) {
                String nullString = null;
                System.out.println("Character at index 0: " + nullString.charAt(0));
            } else {
                System.out.println("String entered: " + userInput);
                System.out.println("Length: " + userInput.length());
            }
        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught!");
            System.out.println("Exception: " + e.getClass().getName());
        }
        
        scanner.close();
    }
}
