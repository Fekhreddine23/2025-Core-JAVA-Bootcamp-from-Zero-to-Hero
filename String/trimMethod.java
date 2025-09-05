package String;

public class trimMethod {
    // remove leading and trailing whitespace from a string
    public static void main(String[] args) {
        String str = "   Hello, World!   ";
        String trimmedStr = str.trim();
        System.out.println("Trimmed: '" + trimmedStr + "'"); // Output: Trimmed: 'Hello, World!'
    }
}
