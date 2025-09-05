package String;

public class compareToIgnoreCase {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "hello";
        
        int result = str1.compareToIgnoreCase(str2);
        
        if (result < 0) {
            System.out.println(str1 + " is less than " + str2);
        } else if (result > 0) {
            System.out.println(str1 + " is greater than " + str2);
        } else {
            System.out.println(str1 + " is equal to " + str2);
        }
    }
}
