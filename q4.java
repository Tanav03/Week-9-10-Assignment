import java.util.Scanner;
import java.util.Arrays;

public class q4 {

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
    
    public static String[] splitUsingCharAt(String text) {
        int length = findLengthWithoutLength(text);
        int wordCount = 0;
        boolean insideWord = false;

        for (int index = 0; index < length; index++) {
            char currentCharacter = text.charAt(index);
            if (currentCharacter != ' ') {
                if (!insideWord) {
                    wordCount++;
                    insideWord = true;
                }
            } else {
                insideWord = false;
            }
        }

        String[] words = new String[wordCount];
        StringBuilder currentWord = new StringBuilder();
        int wordIndex = 0;

        for (int index = 0; index < length; index++) {
            char currentCharacter = text.charAt(index);
            if (currentCharacter != ' ') {
                currentWord.append(currentCharacter);
            } else if (currentWord.length() > 0) {
                words[wordIndex] = currentWord.toString();
                wordIndex++;
                currentWord.setLength(0);
            }
        }

        if (currentWord.length() > 0) {
            words[wordIndex] = currentWord.toString();
        }

        return words;
    }

    public static String[][] createWordLengthTable(String text) {
        String[] words = splitUsingCharAt(text);
        String[][] table = new String[words.length][2];

        for (int index = 0; index < words.length; index++) {
            table[index][0] = words[index];
            table[index][1] = String.valueOf(findLengthWithoutLength(words[index]));
        }

        return table;
    }

    public static int[] findShortestAndLongestWords(String[][] wordLengthTable) {
        if (wordLengthTable.length == 0) {
            return new int[] { -1, -1 };
        }

        int shortestIndex = 0;
        int longestIndex = 0;

        for (int index = 1; index < wordLengthTable.length; index++) {
            int currentLength = Integer.parseInt(wordLengthTable[index][1]);
            int shortestLength = Integer.parseInt(wordLengthTable[shortestIndex][1]);
            int longestLength = Integer.parseInt(wordLengthTable[longestIndex][1]);

            if (currentLength < shortestLength) {
                shortestIndex = index;
            }

            if (currentLength > longestLength) {
                longestIndex = index;
            }
        }

        return new int[] { shortestIndex, longestIndex };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a text line:");
        String text = scanner.nextLine();

        String[][] wordLengthTable = createWordLengthTable(text);
        int[] positions = findShortestAndLongestWords(wordLengthTable);

        System.out.println();
        System.out.printf("%-5s %-20s %-10s%n", "No.", "Word", "Length");
        System.out.println("-----------------------------------------");

        for (int index = 0; index < wordLengthTable.length; index++) {
            System.out.printf("%-5d %-20s %-10s%n", index + 1, wordLengthTable[index][0], wordLengthTable[index][1]);
        }

        if (positions[0] == -1) {
            System.out.println("No words were found in the input text.");
        } else {
            System.out.println("\nShortest word: " + wordLengthTable[positions[0]][0]);
            System.out.println("Longest word: " + wordLengthTable[positions[1]][0]);
            System.out.println("Shortest/longest positions as array: " + Arrays.toString(positions));
        }
        
        scanner.close();
    }
}
