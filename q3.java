import java.util.Scanner;

public class q3 {
    
    public static char[] stringToCharArray(String text) {
        char[] charArray = new char[text.length()];
        
        for (int i = 0; i < text.length(); i++) {
            charArray[i] = text.charAt(i);
        }
        
        return charArray;
    }
    
    public static boolean compareCharArrays(char[] arr1, char[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }
        
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter a string:");
        String text = scanner.nextLine();
        
        char[] userDefinedArray = stringToCharArray(text);
        System.out.println("\nCharacter array using user-defined method:");
        System.out.println(java.util.Arrays.toString(userDefinedArray));
        
        char[] builtInArray = text.toCharArray();
        System.out.println("Character array using toCharArray() method:");
        System.out.println(java.util.Arrays.toString(builtInArray));
        
        boolean areEqual = compareCharArrays(userDefinedArray, builtInArray);
        System.out.println("\nAre both arrays equal? " + areEqual);
        
        scanner.close();
    }
}
