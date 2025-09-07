package inheritance;

public class overloading {
    void sum(int a, int b) {
        System.out.println("Sum of two integers: " + (a + b));
    }

    void sum(double a, double b) {
        System.out.println("Sum of two doubles: " + (a + b));
    }

    void sum(int a, int b, int c) {
        System.out.println("Sum of three integers: " + (a + b + c));
    }

    public static void main(String[] args) {
        overloading obj = new overloading();
        obj.sum(10, 20);           // Calls method with two integer parameters
        obj.sum(10.5, 20.5);       // Calls method with two double parameters
        obj.sum(10, 20, 30);       // Calls method with three integer parameters
    }
}
