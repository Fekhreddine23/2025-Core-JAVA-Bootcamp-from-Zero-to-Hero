package Exception_handling;

public class rethrowingException {
    // Méthode qui lance une exception
    static void methodA() throws Exception {
        throw new Exception("Exception lancée dans methodA");
    }

    // Méthode qui attrape et relance l'exception
    static void methodB() throws Exception {
        try {
            methodA();
        } catch (Exception e) {
            System.out.println("Exception attrapée dans methodB, re-lancement...");
            throw e; // Relancer l'exception
        }
    }

    public static void main(String[] args) {
        try {
            methodB();
        } catch (Exception e) {
            System.out.println("Exception attrapée dans main : " + e.getMessage());
        }
    }
}
