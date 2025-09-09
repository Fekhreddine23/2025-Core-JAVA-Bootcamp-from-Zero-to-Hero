package Interfaces;

/*Qu'est-ce qu'une interface ?
Une interface en Java est un contrat qui définit un ensemble de méthodes abstraites (sans implémentation) que les classes qui l'implémentent doivent obligatoirement fournir. C'est un moyen d'atteindre l'abstraction et de définir un comportement commun pour différentes classes.

Caractéristiques principales
Toutes les méthodes sont abstraites (sauf les méthodes par défaut et statiques)

Ne peut pas être instanciée directement

Une classe peut implémenter plusieurs interfaces

Les variables sont automatiquement public static final*/

  
// Définition de l'interface
interface Animal {
    // Méthode abstraite (doit être implémentée)
    void faireDuBruit();
    
    // Méthode par défaut (optionnelle - Java 8+)
    default void dormir() {
        System.out.println("Zzzz...");
    }
    
    // Méthode statique (Java 8+)
    static void info() {
        System.out.println("Interface Animal");
    }
}

// Interface supplémentaire
interface Deplacer {
    void seDeplacer();
}

// Classe qui implémente l'interface
class Chien implements Animal, Deplacer {
    // Implémentation obligatoire des méthodes abstraites
    @Override
    public void faireDuBruit() {
        System.out.println("Wouf wouf !");
    }
    
    @Override
    public void seDeplacer() {
        System.out.println("Le chien court");
    }
}

class Chat implements Animal, Deplacer {
    @Override
    public void faireDuBruit() {
        System.out.println("Miaou !");
    }
    
    @Override
    public void seDeplacer() {
        System.out.println("Le chat marche silencieusement");
    }
    
    // On peut redéfinir une méthode par défaut (optionnel)
    @Override
    public void dormir() {
        System.out.println("Le chat ronronne en dormant...");
    }
}

// Classe principale pour tester
public class Main {
    public static void main(String[] args) {
        // Polymorphisme avec l'interface
        Animal monChien = new Chien();
        Animal monChat = new Chat();
        
        // Appel des méthodes
        monChien.faireDuBruit();  // Wouf wouf !
        monChat.faireDuBruit();   // Miaou !
        
        monChien.dormir();        // Zzzz... (méthode par défaut)
        monChat.dormir();         // Le chat ronronne en dormant...
        
        // Appel méthode statique
        Animal.info();            // Interface Animal
        
        // Utilisation de l'autre interface
        Deplacer[] animaux = {new Chien(), new Chat()};
        for (Deplacer animal : animaux) {
            animal.seDeplacer();
        }
    }
}