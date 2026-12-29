// Parameterized constructor using 'this' keyword
public class ParameterizedConstructor {
    String name;
    int rollNo;

    ParameterizedConstructor(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    public static void main(String[] args) {
        ParameterizedConstructor s1 = new ParameterizedConstructor("Virat", 32);

        System.out.println("Name: " + s1.name);
        System.out.println("Roll No: " + s1.rollNo);
    }
}
