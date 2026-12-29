// Difference between == (reference) and .equals() (content) for Strings
public class StringComparison {
    public static void main(String[] args) {
        String s1 = "Welcome";
        String s2 = new String("Welcome");

        System.out.println(s1 == s2);      // false (different references)
        System.out.println(s1.equals(s2)); // true (same content)
    }
}
