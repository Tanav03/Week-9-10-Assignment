import java.util.Scanner;

public class q5 {

    public static String classifyCharacter(char character) {
        if (character >= 'A' && character <= 'Z') {
            character = (char) (character + 32);
        }

        if (character >= 'a' && character <= 'z') {
            if (character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u') {
                return "Vowel";
            }

            return "Consonant";
        }

        return "Not a Letter";
    }

    public static int[] countVowelsAndConsonants(String text) {
        int vowels = 0;
        int consonants = 0;

        for (int index = 0; index < text.length(); index++) {
            String classification = classifyCharacter(text.charAt(index));
            if ("Vowel".equals(classification)) {
                vowels++;
            } else if ("Consonant".equals(classification)) {
                consonants++;
            }
        }

        return new int[] { vowels, consonants };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String text = scanner.nextLine();

        int[] counts = countVowelsAndConsonants(text);

        System.out.println();
        System.out.println("Character classification:");
        for (int index = 0; index < text.length(); index++) {
            System.out.println(text.charAt(index) + " -> " + classifyCharacter(text.charAt(index)));
        }

        System.out.println();
        System.out.println("Vowel count: " + counts[0]);
        System.out.println("Consonant count: " + counts[1]);
        
        scanner.close();
    }
}
