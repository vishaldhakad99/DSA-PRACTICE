// Difference between instance variable and static variable
public class InstanceVsStaticVar {
    int a = 10;        // instance variable
    static int b = 20; // static variable

    public static void main(String[] args) {
        InstanceVsStaticVar obj = new InstanceVsStaticVar();

        System.out.println(obj.a);
        System.out.println(InstanceVsStaticVar.b);
        System.out.println(InstanceVsStaticVar.b);
        System.out.println(obj.a);
    }
}
