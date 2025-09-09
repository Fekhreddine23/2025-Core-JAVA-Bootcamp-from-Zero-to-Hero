package inheritance;

// Les imports ne sont pas nécessaires si Animal et Chien sont dans le même package
// import inheritance.Animal;
// import inheritance.Chien;

public class superKeyWord {
    public static void main(String[] args) {
        Chien chien = new Chien("Rex", "Berger Allemand");
        chien.afficherNom(); // Exemple d'utilisation
    }
}