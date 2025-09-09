package inheritance;


public class Overriding {
    public static void main(String[] args) {
        Animal animal1 = new Chien("pepsi","chichi"); // Référence de type Animal, objet de type Chien
        Animal animal2 = new Chat("mimi", "chat europeen");  // Référence de type Animal, objet de type Chat

        animal1.faireSon(); // Affiche : Wouf Wouf ! (polymorphisme à l'exécution)
        animal2.faireSon(); // Affiche : Miaou ! (polymorphisme à l'exécution)
    }
}
