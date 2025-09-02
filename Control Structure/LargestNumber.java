import java.util.ArrayList;
import java.util.Collections;

public class LargestNumber {
    public static void main(String[] args) {
        int a = 12;
        int b = 17;
        int c = 8;

        ArrayList<Integer> x = new ArrayList<>();
        x.add(a);
        x.add(b);
        x.add(c);

        // Printing the largest number
        System.out.println(Collections.max(x) + " is the largest number.");
    }
}