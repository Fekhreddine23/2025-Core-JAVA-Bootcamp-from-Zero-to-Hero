package Exception_handling;

public class userDefinedException {
    // Définition d'une exception personnalisée
    static class AgeException extends Exception {
        public AgeException(String message) {
            super(message);
        }
    }

    // Méthode qui vérifie l'âge
    static void checkAge(int age) throws AgeException {
        if (age < 18) {
            throw new AgeException("Âge insuffisant pour accéder au site.");
        } else {
            System.out.println("Accès autorisé.");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(16); // Cela va lancer une exception
        } catch (AgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        } finally {
            System.out.println("Vérification de l'âge terminée.");
        }
    }
}
