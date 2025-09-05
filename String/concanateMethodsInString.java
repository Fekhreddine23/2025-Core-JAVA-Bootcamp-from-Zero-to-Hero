package String;

public class concanateMethodsInString {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";
        
        // Using concat() method
        String result1 = str1.concat(" ").concat(str2);
        System.out.println("Using concat(): " + result1);
        
        // Using + operator
        String result2 = str1 + " " + str2;
        System.out.println("Using + operator: " + result2);
        
        // Using StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append(str1).append(" ").append(str2);
        System.out.println("Using StringBuilder: " + sb.toString());
    }
}
