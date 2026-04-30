import java.util.Scanner;

public class q4 {

    public static String[][] findCharacterFrequencies(String text) {
        int[] frequency = new int[256];

        for (int index = 0; index < text.length(); index++) {
            int asciiValue = text.charAt(index);
            if (asciiValue < frequency.length) {
                frequency[asciiValue]++;
            }
        }

        int uniqueCount = 0;
        for (int index = 0; index < text.length(); index++) {
            char currentCharacter = text.charAt(index);
            if (currentCharacter < 256 && frequency[currentCharacter] > 0) {
                boolean alreadyCounted = false;
                for (int previous = 0; previous < index; previous++) {
                    if (text.charAt(previous) == currentCharacter) {
                        alreadyCounted = true;
                        break;
                    }
                }
                if (!alreadyCounted) {
                    uniqueCount++;
                }
            }
        }

        String[][] result = new String[uniqueCount][2];
        int row = 0;

        for (int index = 0; index < text.length(); index++) {
            char currentCharacter = text.charAt(index);
            if (currentCharacter < 256 && frequency[currentCharacter] > 0) {
                boolean alreadyCounted = false;
                for (int previous = 0; previous < index; previous++) {
                    if (text.charAt(previous) == currentCharacter) {
                        alreadyCounted = true;
                        break;
                    }
                }

                if (!alreadyCounted) {
                    result[row][0] = currentCharacter == ' ' ? "[space]" : String.valueOf(currentCharacter);
                    result[row][1] = String.valueOf(frequency[currentCharacter]);
                    row++;
                }
            }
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

        String[][] table = findCharacterFrequencies(text);
        displayFrequencyTable(table);

        scanner.close();
    }
}
