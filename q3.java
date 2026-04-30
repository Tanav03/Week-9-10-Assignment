import java.util.Scanner;

public class q3 {

    public static char findFirstNonRepeatingCharacter(String text) {
        int[] frequency = new int[256];

        for (int index = 0; index < text.length(); index++) {
            int asciiValue = text.charAt(index);
            if (asciiValue < frequency.length) {
                frequency[asciiValue]++;
            }
        }

        for (int index = 0; index < text.length(); index++) {
            char currentCharacter = text.charAt(index);
            if (currentCharacter < 256 && frequency[currentCharacter] == 1) {
                return currentCharacter;
            }
        }

        return '\0';
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String text = scanner.nextLine();

        char result = findFirstNonRepeatingCharacter(text);

        if (result == '\0') {
            System.out.println("No non-repeating character found.");
        } else {
            System.out.println("First non-repeating character: " + result);
        }

        scanner.close();
    }
}
