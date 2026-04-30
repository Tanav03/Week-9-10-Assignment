import java.util.Scanner;

public class q5 {

    public static char[] uniqueCharacters(String text) {
        char[] temp = new char[text.length()];
        int uniqueCount = 0;

        for (int outerIndex = 0; outerIndex < text.length(); outerIndex++) {
            char currentCharacter = text.charAt(outerIndex);
            boolean isUnique = true;

            for (int innerIndex = 0; innerIndex < outerIndex; innerIndex++) {
                if (text.charAt(innerIndex) == currentCharacter) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                temp[uniqueCount] = currentCharacter;
                uniqueCount++;
            }
        }

        char[] result = new char[uniqueCount];
        for (int index = 0; index < uniqueCount; index++) {
            result[index] = temp[index];
        }

        return result;
    }

    public static String[][] findFrequenciesUsingUniqueCharacters(String text) {
        char[] unique = uniqueCharacters(text);
        int[] frequency = new int[256];

        for (int index = 0; index < text.length(); index++) {
            int asciiValue = text.charAt(index);
            if (asciiValue < frequency.length) {
                frequency[asciiValue]++;
            }
        }

        String[][] result = new String[unique.length][2];

        for (int index = 0; index < unique.length; index++) {
            char currentCharacter = unique[index];
            result[index][0] = currentCharacter == ' ' ? "[space]" : String.valueOf(currentCharacter);
            result[index][1] = currentCharacter < 256 ? String.valueOf(frequency[currentCharacter]) : "0";
        }

        return result;
    }

    public static void displayFrequencyTable(String[][] table) {
        System.out.printf("%-12s %-10s%n", "Character", "Frequency");
        System.out.println("------------------------");

        for (int index = 0; index < table.length; index++) {
            System.out.printf("%-12s %-10s%n", table[index][0], table[index][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String text = scanner.nextLine();

        String[][] table = findFrequenciesUsingUniqueCharacters(text);
        displayFrequencyTable(table);

        scanner.close();
    }
}
