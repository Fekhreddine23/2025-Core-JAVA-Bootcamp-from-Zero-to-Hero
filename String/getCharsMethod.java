package String;

public class getCharsMethod {   
    public static void main(String[] args) {
        String str = "Hello, World!";
        char[] buffer = new char[5];
        str.getChars(7, 12, buffer, 0);
        System.out.println(buffer); // Output: World
    }
    
}
