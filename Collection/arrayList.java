package Collection;

import java.util.ArrayList;

public class arrayList {
        public static void main(String[] args) {
            ArrayList<String> fruits = new ArrayList<>();
            fruits.add("Pomme");
            fruits.add("Banane");
            fruits.add("Orange");

            for (String fruit : fruits) {
                System.out.println(fruit);
            }
        }
}
