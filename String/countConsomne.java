package String;

public class countConsomne {
    // count the number of consonants in a string
    public static void main(String[] args) {
        String str = "Hello, World!";
        int consonantCount = 0;
        int vowelCount = 0;
        
        for (char c : str.toCharArray()) {
            if (Character.isLetter(c) && !"AEIOUaeiou".contains(String.valueOf(c))) {
                consonantCount++;
            }else if ("AEIOUaeiou".contains(String.valueOf(c))) {
                vowelCount++;
            }
        }
        
        System.out.println("Number of consonants: " + consonantCount); 
        System.out.println("Number of vowel : " + vowelCount);      // 3
// Output: Number of consonants: 7
    }
}
