package Exception_handling;

public class handlingException {
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]); // Cela va lancer une exception
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : Index hors limites.");
        } finally {
            System.out.println("Bloc finally exécuté.");
        }
    } 
}
