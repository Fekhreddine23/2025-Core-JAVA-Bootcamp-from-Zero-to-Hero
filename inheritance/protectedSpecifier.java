package inheritance;
import inheritance.Animal;
public class protectedSpecifier {
    public static void main(String[] args) {
        Animal animal = new Animal("Lion");
        animal.afficherNom(); // Accès autorisé car afficherNom() est public

        Chien chien = new Chien("Rex", "Berger Allemand");
        chien.afficherNom(); // Accès autorisé via la méthode publique de la sous-classe
    }
}
