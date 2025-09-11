package Collection;

public class hashMap {
    public static void main(String[] args) {
        java.util.HashMap<String, Integer> map = new java.util.HashMap<>();

        // Ajouter des paires clé-valeur
        map.put("Alice", 30);
        map.put("Bob", 25);
        map.put("Charlie", 35);

        System.out.println("Contenu de la HashMap : " + map);

        // Accéder à une valeur via sa clé
        int ageBob = map.get("Bob");
        System.out.println("Âge de Bob : " + ageBob);

        // Vérifier si une clé existe
        boolean hasAlice = map.containsKey("Alice");
        System.out.println("La clé 'Alice' existe-t-elle ? " + hasAlice);

        // Supprimer une paire clé-valeur
        map.remove("Charlie");
        System.out.println("Contenu de la HashMap après suppression : " + map);
    }
}
