import java.util.Scanner;

public class q2 {
    
    public static String createSubstringUsingCharAt(String text, int startIndex, int endIndex) {
        if (startIndex < 0 || endIndex > text.length() || startIndex > endIndex) {
            return "";
        }
        
        StringBuilder substring = new StringBuilder();
        for (int i = startIndex; i < endIndex; i++) {
            substring.append(text.charAt(i));
        }
        return substring.toString();
    }
    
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
        
        System.out.println("Enter a string:");
        String text = scanner.nextLine();
        
        System.out.println("Enter start index:");
        int startIndex = scanner.nextInt();
        
        System.out.println("Enter end index:");
        int endIndex = scanner.nextInt();
        
        String substringCharAt = createSubstringUsingCharAt(text, startIndex, endIndex);
        System.out.println("\nSubstring using charAt() method: " + substringCharAt);
        
        String substringBuiltIn = text.substring(startIndex, endIndex);
        System.out.println("Substring using substring() method: " + substringBuiltIn);
        
        boolean areEqual = compareStringsUsingCharAt(substringCharAt, substringBuiltIn);
        System.out.println("\nAre both substrings equal? " + areEqual);
        
        scanner.close();
    }
}
