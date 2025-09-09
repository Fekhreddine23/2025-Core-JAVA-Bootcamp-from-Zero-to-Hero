package Interfaces;

 interface Activities {
    void eat();
    void sleep();
    void work();
    void play();
}

public class InnerActivities {
    public static void main(String[] args) {
        // Implémentation de l'interface via une classe anonyme
        Activities myActivities = new Activities() {
            @Override
            public void eat() {
                System.out.println("Eating...");
            }

            @Override
            public void sleep() {
                System.out.println("Sleeping...");
            }

            @Override
            public void work() {
                System.out.println("Working...");
            }

            @Override
            public void play() {
                System.out.println("Playing...");
            }
        };

        // Utilisation des méthodes de l'interface
        myActivities.eat();
        myActivities.sleep();
        myActivities.work();
        myActivities.play();
    }

    
}
