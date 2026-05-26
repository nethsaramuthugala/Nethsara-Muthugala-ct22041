import java.util.Scanner;

public class DigitCounter {

    // Method to return the number of digits in an integer
    public static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }

        int count = 0;
        number = Math.abs(number); // Handle negative numbers if passed directly

        while (number > 0) {
            count++;
            number /= 10; // Remove the last digit
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter an integer (or a negative number to stop): ");
            int input = scanner.nextInt();

            if (input < 0) {
                System.out.println("Negative number entered. Exiting program.");
                break; // Stop the repetition
            }

            int digits = countDigits(input);
            System.out.println("The number " + input + " has " + digits + " digit(s).\n");
        }

        scanner.close();
    }
}