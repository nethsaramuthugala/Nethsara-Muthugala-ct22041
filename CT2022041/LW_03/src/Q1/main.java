import java.util.Scanner;

public class SmallestOfThree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for three integers
        System.out.print("Enter first integer: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second integer: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter third integer: ");
        int num3 = scanner.nextInt();

        // Assume the first number is the smallest initially
        int smallest = num1;

        // Compare with the second number
        if (num2 < smallest) {
            smallest = num2;
        }

        // Compare with the third number
        if (num3 < smallest) {
            smallest = num3;
        }

        // Output the result
        System.out.println("The smallest number is: " + smallest);

        scanner.close();
    }
}