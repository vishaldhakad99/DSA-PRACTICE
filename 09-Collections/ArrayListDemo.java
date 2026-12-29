import java.util.ArrayList;
import java.util.List;

// Basic ArrayList operations
public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Virat");
        list.add("Dhoni");
        list.add("Sachin");
        list.add("Rohit");
        list.add("Jadeja");
        System.out.println(list);

        list.add(2, "Bumrah");
        System.out.println(list);

        System.out.println(list.get(3));
        System.out.println(list);

        list.set(4, "Ashwin");
        System.out.println(list);

        list.remove(3);
        System.out.println(list);

        list.remove("Ashwin");
        System.out.println(list);

        System.out.println(list.indexOf("Dhoni"));
    }
}
