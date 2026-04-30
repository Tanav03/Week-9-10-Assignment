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

    public static boolean compareStringArrays(String[] firstArray, String[] secondArray) {
        if (firstArray.length != secondArray.length) {
            return false;
        }

        for (int index = 0; index < firstArray.length; index++) {
            if (!firstArray[index].equals(secondArray[index])) {
                return false;
            }
        }

        return true;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a text line:");
        String text = scanner.nextLine();

        String[] customWords = splitUsingCharAt(text);
        String[] builtInWords = text.trim().isEmpty() ? new String[0] : text.trim().split("\\s+");

        System.out.println("Custom split result: " + Arrays.toString(customWords));
        System.out.println("Built-in split result: " + Arrays.toString(builtInWords));
        System.out.println("Arrays match: " + compareStringArrays(customWords, builtInWords));
        
        scanner.close();
    }
}
