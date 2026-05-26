import java.util.Scanner;

public class WordReplacer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        System.out.print("Enter the word you want to replace: ");
        String targetWord = scanner.nextLine();

        System.out.print("Enter the new replacement word: ");
        String replacementWord = scanner.nextLine();

        // Replace occurrences of the target word
        // Note: .replace() replaces literal text, whereas .replaceAll() uses regex.
        String newSentence = sentence.replace(targetWord, replacementWord);

        System.out.println("\nModified Sentence:");
        System.out.println(newSentence);

        scanner.close();
    }
}