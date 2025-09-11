package Collection;

public class sortingArrayListInteger {
    public static void main(String[] args) {
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        list.add(42);
        list.add(7);
        list.add(19);

        System.out.println("Avant le tri : " + list);

        java.util.Collections.sort(list);

        System.out.println("Après le tri : " + list);
    }
}
