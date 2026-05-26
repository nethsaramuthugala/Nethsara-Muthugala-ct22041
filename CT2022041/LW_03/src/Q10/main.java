import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word or phrase: ");
        String input = scanner.nextLine();

        // Clean the string: remove non-alphanumeric characters and convert to lower case
        String cleanStr = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Reverse the string using a loop
        String reversed = "";
        for (int i = cleanStr.length() - 1; i >= 0; i--) {
            reversed += cleanStr.charAt(i);
        }

        // Check if the cleaned string matches the reversed string
        if (cleanStr.equals(reversed) && !cleanStr.isEmpty()) {
            System.out.println("\"" + input + "\" is a palindrome.");
        } else {
            System.out.println("\"" + input + "\" is NOT a palindrome.");
        }

        scanner.close();
    }
}