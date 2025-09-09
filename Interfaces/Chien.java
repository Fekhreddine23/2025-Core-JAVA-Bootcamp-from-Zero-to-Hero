package Interfaces;

// Interface principale
interface Animal {
    
    // Interface imbriquée
    interface Compagnon {
        void interagir();
        String getNom();
    }
    
    // Méthode de l'interface principale
    void faireDuBruit();
}

// Classe implémentant l'interface imbriquée
class ChienCompagnon implements Animal.Compagnon {
    private String nom;
    
    public ChienCompagnon(String nom) {
        this.nom = nom;
    }
    
    @Override
    public void interagir() {
        System.out.println(nom + " remue la queue et aboie joyeusement!");
    }
    
    @Override
    public String getNom() {
        return nom;
    }
}

// Classe implémentant l'interface principale
class Chien implements Animal {
    private Animal.Compagnon compagnon;
    
    public Chien(String nom) {
        this.compagnon = new ChienCompagnon(nom);
    }
    
    @Override
    public void faireDuBruit() {
        System.out.println("Wouf Wouf!");
    }
    
    public void jouer() {
        compagnon.interagir();
    }
    
    public String getNom() {
        return compagnon.getNom();
    }

    // Ajout de la méthode main pour l'exécution
    public static void main(String[] args) {
        Chien monChien = new Chien("Pepsi");
        monChien.faireDuBruit();
        monChien.jouer();
        System.out.println("Mon chien s'appelle " + monChien.getNom());
    }
}

// Classe de test
// La classe ExempleSimple a été déplacée dans son propre fichier ExempleSimple.java