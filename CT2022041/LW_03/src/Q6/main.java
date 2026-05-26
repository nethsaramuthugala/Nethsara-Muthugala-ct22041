public class NumberGrid {
    public static void main(String[] args) {
        for (int i = 10; i <= 49; i++) {
            System.out.print(i + " ");

            // Move to the next line after every number ending in 9
            if (i % 10 == 9) {
                System.out.println();
            }
        }
    }
}