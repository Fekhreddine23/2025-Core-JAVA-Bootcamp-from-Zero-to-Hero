package Collection;

public class findSizeArrayList {
    public static void main(String[] args) {
        java.util.ArrayList<String> list = new java.util.ArrayList<>();
        list.add("Element 1");
        list.add("Element 2");
        list.add("Element 3");

        int size = list.size();
        System.out.println("Taille de l'ArrayList : " + size);
    }
}
