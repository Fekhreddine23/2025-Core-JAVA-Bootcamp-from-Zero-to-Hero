package Collection;

public class sortingArrayList {
    public static void main(String[] args) {
        java.util.ArrayList<String> list = new java.util.ArrayList<>();
        list.add("Banana");
        list.add("Apple");
        list.add("Orange");

        System.out.println("Avant le tri : " + list);

        java.util.Collections.sort(list);

        System.out.println("Après le tri : " + list);
    }
}
