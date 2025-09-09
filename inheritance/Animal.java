package inheritance;

public class Animal {
    protected String nom;

    public Animal(String nom) {
        this.nom = nom;
    }

    public void afficherNom() {
        System.out.println("Nom de l'animal : " + nom);
    }


    public void faireSon() {
        System.out.println("Son d'animal !");
    }
}