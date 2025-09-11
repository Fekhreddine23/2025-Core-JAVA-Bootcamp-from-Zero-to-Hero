package Collection;

public class copyingArray {
    private static final copyingArray CopyingArray = null;

    public static <T> T[] copyArray(T[] original) {
        if (original == null) {
            throw new IllegalArgumentException("Le tableau original ne peut pas être nul.");
        }
        T[] copy = java.util.Arrays.copyOf(original, original.length);
        return copy;
    }

     public static void main(String[] args) {
        String[] tab = {"Java", "Python", "C++"};
        String[] copie = CopyingArray.copyArray(tab);

        System.out.println("Original : " + java.util.Arrays.toString(tab));
        System.out.println("Copie    : " + java.util.Arrays.toString(copie));
    }
}   
