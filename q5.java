import java.util.Scanner;

public class q5 {
    
    public static void generateStringIndexOutOfBoundsException(String text) {
        try {
            System.out.println("String: " + text);
            System.out.println("Length: " + text.length());
            System.out.println("Trying to access character at index beyond length...");
            
            char ch = text.charAt(text.length());
            System.out.println("Character: " + ch);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e.getClass().getName());
            System.out.println("Message: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void demonstrateStringIndexOutOfBoundsException(String text, int index) {
        try {
            System.out.println("String: " + text);
            System.out.println("Length: " + text.length());
            System.out.println("Trying to access character at index: " + index);
            
            char ch = text.charAt(index);
            System.out.println("Character at index " + index + ": " + ch);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception caught!");
            System.out.println("Exception type: " + e.getClass().getName());
            System.out.println("Message: " + e.getMessage());
            System.out.println("Stack trace:");
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Q5: StringIndexOutOfBoundsException Demonstration ===\n");
        
        System.out.println("--- Example 1: Direct StringIndexOutOfBoundsException ---");
        generateStringIndexOutOfBoundsException("Hello");
        
        System.out.println("\n--- Example 2: Handling StringIndexOutOfBoundsException ---");
        System.out.println("Enter a string:");
        String userText = scanner.nextLine();
        
        System.out.println("Enter an index to access:");
        int userIndex = scanner.nextInt();
        
        demonstrateStringIndexOutOfBoundsException(userText, userIndex);
        
        System.out.println("\n--- Example 3: Demonstrating with Negative Index ---");
        demonstrateStringIndexOutOfBoundsException("Java", -1);
        
        System.out.println("\n--- Example 4: Demonstrating with Index Equal to Length ---");
        demonstrateStringIndexOutOfBoundsException("Programming", 11);
        
        scanner.close();
    }
}
