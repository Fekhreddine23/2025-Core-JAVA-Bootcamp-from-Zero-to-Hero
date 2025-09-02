import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for the number
        System.out.print("Enter a number to display its multiplication table: ");
        int N = scanner.nextInt();

        // Validate input (optional, to ensure positive number)
        if (N < 0) {
            System.out.println("Please enter a non-negative number.");
            return;
        }

        // Loop from 1 to 10 to print the multiplication table
        for (int i = 1; i <= 10; i++) {
            // Print the ith multiple of N
            System.out.println(N + " * " + i + " = " + (N * i));
        }

        // Close the scanner
        scanner.close();
    }
}