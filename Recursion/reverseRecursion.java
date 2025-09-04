//find reverse number using recursion

package Recursion;
import java.util.Scanner;
public class reverseRecursion {
    public static int reverse(int n, int rev) {
        if (n == 0) {
            return rev;
        } else {
            rev = rev * 10 + n % 10;
            return reverse(n / 10, rev);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int reversedNumber = reverse(num, 0);
        System.out.println("Reversed Number: " + reversedNumber);
        sc.close();
    }
}