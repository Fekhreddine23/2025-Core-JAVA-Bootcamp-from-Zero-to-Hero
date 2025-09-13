package exos;

public class longestSortedSequence {

/*Écrivez une méthode nommée longestSortedSequence qui accepte un tableau d'entiers en paramètre et renvoie la longueur de la plus longue séquence triée (non décroissante) d'entiers du tableau.

Par exemple, si une variable nommée array stocke les valeurs suivantes :

int[] array1 = {3, 8, 10, 1, 9, 14, -3, 0, 14, 207, 56, 98, 12};

Alors l'appel de longestSortedSequence(array1) doit renvoyer 4, car la plus longue séquence triée du tableau contient quatre valeurs (la séquence -3, 0, 14, 207). Notez que sorted signifie non décroissant, ce qui signifie que la séquence peut contenir des doublons. Par exemple, si le tableau contient les valeurs suivantes :

int[] array2 = {17, 42, 3, 5, 5, 5, 8, 2, 4, 6, 1, 19};

La méthode renvoie alors 5 pour la longueur de la séquence la plus longue (la séquence 3, 5, 5, 5, 8). Votre méthode doit renvoyer 0 si un tableau vide lui est transmis. Elle doit renvoyer 1 si un tableau entièrement en ordre décroissant ou ne contient qu'un seul élément lui est transmis.

Contraintes : Vous ne pouvez pas utiliser de structures de données auxiliaires (tableaux, listes, chaînes, etc.) pour résoudre ce problème. Votre méthode ne doit pas modifier le tableau transmis. */
public static int longestSortedSequence(int[] array) {
        if (array.length == 0) {
            return 0;
        }

        int maxLength = 1;
        int currentLength = 1;

        for (int i = 1; i < array.length; i++) {
            if (array[i] >= array[i - 1]) {
                currentLength++;
            } else {
                if (currentLength > maxLength) {
                    maxLength = currentLength;
                }
                currentLength = 1;
            }
        }

        if (currentLength > maxLength) {
            maxLength = currentLength;
        }

        return maxLength;
    }
    public static void main(String[] args) {
        int[] array1 = {3, 8, 10, 1, 9, 14, -3, 0, 14, 207, 56, 98, 12};
        int[] array2 = {17, 42, 3, 5, 5, 5, 8, 2, 4, 6, 1, 19};
        int[] array3 = {};
        int[] array4 = {5};
        int[] array5 = {9, 7, 5, 3, 1};

        System.out.println("Longest sorted sequence in array1: " + longestSortedSequence(array1)); // Expected: 4
        System.out.println("Longest sorted sequence in array2: " + longestSortedSequence(array2)); // Expected: 5
        System.out.println("Longest sorted sequence in array3: " + longestSortedSequence(array3)); // Expected: 0
        System.out.println("Longest sorted sequence in array4: " + longestSortedSequence(array4)); // Expected: 1
        System.out.println("Longest sorted sequence in array5: " + longestSortedSequence(array5)); // Expected: 1
    }

    
}
