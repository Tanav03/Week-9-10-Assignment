import java.util.Scanner;

public class q1 {
    
    public static boolean compareStringsUsingCharAt(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter first string:");
        String string1 = scanner.nextLine();
        
        System.out.println("Enter second string:");
        String string2 = scanner.nextLine();
        
        boolean resultCharAt = compareStringsUsingCharAt(string1, string2);
        System.out.println("\nComparison using charAt() method: " + resultCharAt);
        
        boolean resultEquals = string1.equals(string2);
        System.out.println("Comparison using equals() method: " + resultEquals);
        
        if (resultCharAt == resultEquals) {
            System.out.println("Both methods returned the same result: " + resultCharAt);
        } else {
            System.out.println("Results differ!");
        }
        
        scanner.close();
    }
}
