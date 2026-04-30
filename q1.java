import java.util.Scanner;

public class q1 {

    public static int findLengthWithoutLength(String text) {
        int count = 0;

        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException exception) {
                return count;
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String text = scanner.next();

        int customLength = findLengthWithoutLength(text);
        int builtInLength = text.length();

        System.out.println("Length using charAt() and exception handling: " + customLength);
        System.out.println("Length using length() method: " + builtInLength);
        
        scanner.close();
    }
}
