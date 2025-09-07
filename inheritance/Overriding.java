package inheritance;

// Super-classe
class Animal {
    public void faireSon() {
        System.out.println("Son générique d'un animal");
    }
}

// Sous-classe
class Chien extends Animal {
    @Override
    public void faireSon() {
        System.out.println("Wouf Wouf !");
    }
}

// Sous-classe
class Chat extends Animal {
    @Override
    public void faireSon() {
        System.out.println("Miaou !");
    }
}

public class Overriding {
    public static void main(String[] args) {
        Animal animal1 = new Chien(); // Référence de type Animal, objet de type Chien
        Animal animal2 = new Chat();  // Référence de type Animal, objet de type Chat

        animal1.faireSon(); // Affiche : Wouf Wouf ! (polymorphisme à l'exécution)
        animal2.faireSon(); // Affiche : Miaou ! (polymorphisme à l'exécution)
    }
}
