package inheritance;

public class Chien extends Animal {
    private String race;

    public Chien(String nom, String race) {
        super(nom);
        this.race = race;
    }

    @Override
    public void afficherNom() {
        System.out.println("Nom du chien : " + nom + ", Race : " + race);
    }

    public void faireSon() {
        System.out.println("Wouf Wouf !");
    }
}