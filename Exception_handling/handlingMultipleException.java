package Exception_handling;

public class handlingMultipleException {
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]); // Cela va lancer une exception
            int result = 10 / 0; // Cela va lancer une autre exception
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : Index hors limites.");
        } catch (ArithmeticException e) {
            System.out.println("Erreur : Division par zéro.");
        } finally {
            System.out.println("Bloc finally exécuté.");
        }
    }
}
