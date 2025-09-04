package Recursion;

import java.util.Scanner;

public class exRecursion {


    //compute factorial of given a number using recursion
    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number to compute its factorial: "); // Afficher la question avant la saisie
        int number = input.nextInt();
        int result = factorial(number);
        System.out.println("Factorial of given number is: " + result); // Correction du mot "nulber"
    }

    
}
