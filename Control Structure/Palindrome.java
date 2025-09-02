import java.util.Scanner;

public class Palindrome {
    
    public static void isPalindromeNumber() {
        Scanner sc = new Scanner(System.in);

    // n : nombre saisi par l'utilisateur
    // sum : va contenir le nombre inversé (initialisé à 0)
    // r : reste de la division (dernier chiffre
    //temp : sauvegarde du nombre original

        int n, sum = 0, r, temp;
        System.out.println("Enter a number: ");     
        n = sc.nextInt();
        temp = n;
        
        while (n > 0) {
            r = n % 10;   // Étape 1: obtenir le dernier chiffre
            sum = (sum * 10) + r; // // Étape 2: construire le nombre inversé
            n = n / 10; // Étape 3: supprimer le dernier chiffre    
        }
        
        if (temp == sum) {
            System.out.println(temp + " is a palindrome number.");
        } else {
            System.out.println(temp + " is not a palindrome number.");
        }
        sc.close();
    }
    
    // Méthode main pour exécuter le programme
    public static void main(String[] args) {
        isPalindromeNumber();
    }



    /*🧮 Exemple pas à pas avec n = 121

     r = n % 10;        // r = 121 % 10 = 1
    sum = (sum * 10) + r; // sum = (0 * 10) + 1 = 1
    n = n / 10;        // n = 121 / 10 = 12




Itération	 n	  n > 0	    r = n % 10	 sum = (sum × 10) + r	    n = n / 10
Début	    121	  true	        -         	0	                        -
1ère	    121	  true	        1	      (0 × 10) + 1 = 1	            12
2ème	    12	  true	        2	      (1 × 10) + 2 = 12	            1
3ème	    1	  true 	        1	      (12 × 10) + 1 = 121	        0
Fin	        0	  false	        -	       -	                        - 

*/
}