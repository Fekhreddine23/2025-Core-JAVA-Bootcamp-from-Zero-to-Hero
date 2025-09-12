package Exception_handling;

public class throwException {
    // Méthode qui lance une exception
    static void lancerException() throws Exception {
        throw new Exception("Ceci est une exception lancée !");
    }

    public static void main(String[] args) {
        try {
            lancerException();
        } catch (Exception e) {
            System.out.println("Exception attrapée : " + e.getMessage());
        }
    }

}
