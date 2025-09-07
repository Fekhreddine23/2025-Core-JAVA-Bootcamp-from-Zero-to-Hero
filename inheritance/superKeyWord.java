package inheritance;

class Animal {
    String nom;

    // Constructeur de la super-classe
    public Animal(String nom) {
        this.nom = nom;
        System.out.println("Constructeur Animal appelé : " + nom);
    }
}

class Chien extends Animal {
    String race;

    // Constructeur de la sous-classe
    public Chien(String nom, String race) {
        super(nom); // Appelle le constructeur de la super-classe
        this.race = race;
        System.out.println("Constructeur Chien appelé : " + race);
    }
}

public class superKeyWord {
    public static void main(String[] args) {
        Chien chien = new Chien("Rex", "Berger Allemand");
    }
}