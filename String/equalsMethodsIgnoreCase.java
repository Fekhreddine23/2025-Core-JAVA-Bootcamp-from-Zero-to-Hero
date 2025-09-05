package String;

public class equalsMethodsIgnoreCase {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "hello";
        
        boolean isEqual = str1.equals(str2);
        boolean isEqualIgnoreCase = str1.equalsIgnoreCase(str2);
        
        System.out.println("Using equals: " + isEqual); // Output: false
        System.out.println("Using equalsIgnoreCase: " + isEqualIgnoreCase); // Output: true
    }
     
}
