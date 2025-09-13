package exos;

/* Plusieurs propriétés de conception pour un problème sont présentées ci-dessous. 
   Utilisez ces propriétés pour écrire toutes les classes et/ou interfaces nécessaires 
   pour une solution au problème. Concentrez-vous sur la structure des classes et l'interaction. */

// Interface pour les objets volants
interface Flying {
    void fly();
}

// Classe abstraite Animal
abstract class Animal {
    // Méthodes par défaut
    public void move() {
        System.out.println("This animal moves forward");
    }
    
    public void speak() {
        System.out.println("This animal speaks");
    }
}

// Classe Goose (oie) qui étend Animal et implémente Flying
class Goose extends Animal implements Flying {
    @Override
    public void move() {
        System.out.println("This goose moves forward");
    }
    
    @Override
    public void speak() {
        System.out.println("This goose speaks");
    }
    
    @Override
    public void fly() {
        System.out.println("The goose is flying gracefully");
    }
}

// Classe Lynx (lynx) qui étend Animal
class Lynx extends Animal {
    @Override
    public void move() {
        System.out.println("This lynx moves forward");
    }
    
    @Override
    public void speak() {
        System.out.println("This lynx speaks");
    }
}

// Classe Airplane (avion) qui implémente Flying
class Airplane implements Flying {
    @Override
    public void fly() {
        System.out.println("The airplane is flying at high altitude");
    }
}

// Classe de test principale
public class Main {
    public static void main(String[] args) {
        // Stockage dans des variables de type Flying
        Flying[] flyingObjects = new Flying[2];
        flyingObjects[0] = new Goose();     // Goose est Flying
        flyingObjects[1] = new Airplane();  // Airplane est Flying

        System.out.println("=== Objets volants ===");
        for (Flying obj : flyingObjects) {
            obj.fly();  // Chaque objet vole à sa manière
        }

        // Utilisation des animaux
        Animal[] animals = new Animal[2];
        animals[0] = new Goose();
        animals[1] = new Lynx();

        System.out.println("\n=== Animaux ===");
        for (Animal animal : animals) {
            animal.move();
            animal.speak();
            
            // Vérification si l'animal peut voler
            if (animal instanceof Flying) {
                ((Flying) animal).fly();
            }
            System.out.println();
        }
    }
}