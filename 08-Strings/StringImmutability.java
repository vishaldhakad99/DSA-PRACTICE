// Strings are immutable in Java
public class StringImmutability {
    public static void main(String[] args) {
        String s1 = "Welcome";
        String s2 = s1.concat(" to Java");

        System.out.println(s1);
        System.out.println(s2);
    }
}
