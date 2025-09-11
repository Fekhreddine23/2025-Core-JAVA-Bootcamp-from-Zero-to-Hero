package Collection;

import java.util.Arrays;

public class GenericArray<T> {
    private T[] array;
    
    // Constructeur
    @SuppressWarnings("unchecked")
    public GenericArray(int size) {
        array = (T[]) new Object[size];
    }
    
    // Méthode pour définir un élément
    public void setElement(int index, T element) {
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Index invalide: " + index);
        }
        array[index] = element;
    }
    
    // Méthode pour obtenir un élément
    public T getElement(int index) {
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Index invalide: " + index);
        }
        return array[index];
    }
    
    // Méthode pour obtenir la taille du tableau
    public int getSize() {
        return array.length;
    }
    
    // Méthode pour afficher le tableau
    public void display() {
        System.out.println(Arrays.toString(array));
    }
    
    // Méthode pour rechercher un élément
    public boolean contains(T element) {
        for (T item : array) {
            if (item != null && item.equals(element)) {
                return true;
            }
        }
        return false;
    }
}
