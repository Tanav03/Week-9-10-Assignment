import java.util.Scanner;
import java.util.Arrays;

public class q2 {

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

    public static char[] findUniqueCharacters(String text) {
        int length = findLengthWithoutLength(text);
        char[] uniqueCharacters = new char[length];
        int uniqueCount = 0;

        for (int outerIndex = 0; outerIndex < length; outerIndex++) {
            char currentCharacter = text.charAt(outerIndex);
            boolean isUnique = true;

            for (int innerIndex = 0; innerIndex < outerIndex; innerIndex++) {
                if (text.charAt(innerIndex) == currentCharacter) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                uniqueCharacters[uniqueCount] = currentCharacter;
                uniqueCount++;
            }
        }

        char[] result = new char[uniqueCount];
        for (int index = 0; index < uniqueCount; index++) {
            result[index] = uniqueCharacters[index];
        }

        return result;
    }

    public static String formatCharacters(char[] characters) {
        String[] display = new String[characters.length];

        for (int index = 0; index < characters.length; index++) {
            display[index] = characters[index] == ' ' ? "[space]" : String.valueOf(characters[index]);
        }

        return Arrays.toString(display);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String text = scanner.nextLine();

        char[] uniqueCharacters = findUniqueCharacters(text);

        System.out.println("Unique characters: " + formatCharacters(uniqueCharacters));

        scanner.close();
    }
}
