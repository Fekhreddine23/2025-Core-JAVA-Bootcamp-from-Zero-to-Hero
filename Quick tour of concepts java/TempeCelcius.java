import java.util.Scanner;

public class TempeCelcius {

    // celcius to fahrenheit
    public static void main(String[] args) {
        Double temperature;
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("enter Temperature in celcius "  );
            temperature = input.nextDouble();
        }
        temperature = (temperature * 9/5) + 32;
        System.out.println("Temperature in fahrenheit is " + temperature);

    }

}
