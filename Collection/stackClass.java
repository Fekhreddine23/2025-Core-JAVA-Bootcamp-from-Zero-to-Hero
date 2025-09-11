package Collection;

public class stackClass {
    public static void main(String[] args) {
        java.util.Stack<String> stack = new java.util.Stack<>();

        // Ajouter des éléments à la pile
        stack.push("Premier");
        stack.push("Deuxième");
        stack.push("Troisième");

        System.out.println("Contenu de la pile : " + stack);

        // Retirer le sommet de la pile
        String sommet = stack.pop();
        System.out.println("Élément retiré : " + sommet);
        System.out.println("Contenu de la pile après le pop : " + stack);

        // Consulter le sommet sans le retirer
        String sommetSansRetirer = stack.peek();
        System.out.println("Sommet sans le retirer : " + sommetSansRetirer);
        System.out.println("Contenu de la pile après le peek : " + stack);
    }
}
