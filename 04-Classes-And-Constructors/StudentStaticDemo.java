// Static variable is shared across all objects of the class
public class StudentStaticDemo {
    int rollNo;
    String name;
    static String institute = "Cybrom";

    void display() {
        System.out.println("Roll No of student: " + rollNo);
        System.out.println("Name of student: " + name);
        System.out.println("Name of institute: " + StudentStaticDemo.institute);
        System.out.println();
    }

    public static void main(String[] args) {
        StudentStaticDemo s1 = new StudentStaticDemo();
        s1.name = "Ravi";
        s1.rollNo = 101;
        StudentStaticDemo.institute = "IIT Cybrom";

        StudentStaticDemo s2 = new StudentStaticDemo();
        s2.name = "Ramesh";
        s2.rollNo = 102;
        StudentStaticDemo.institute = "IIT Cybrom";

        s1.display();
        s2.display();
    }
}
