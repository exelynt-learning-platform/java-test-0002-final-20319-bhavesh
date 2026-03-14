public class NumberPattern {
    public static void main(String[] args) {
        int rows = 5; // Total number of rows in the pattern

        for (int i = 1; i <= rows; i++) {
            // 1. Print leading spaces for alignment
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }

            // 2. Print ascending numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            // 3. Print descending numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }

            // Move to the next line after each row
            System.out.println();
        }
    }
}