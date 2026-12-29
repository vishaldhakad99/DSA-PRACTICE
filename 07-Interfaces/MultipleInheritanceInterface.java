// Multiple inheritance using interfaces
interface Father {
    void gardening();
}

interface Mother {
    void cooking();
}

class Child implements Father, Mother {
    @Override
    public void cooking() {
        System.out.println("Child inherits cooking from mother");
    }

    @Override
    public void gardening() {
        System.out.println("Child inherits gardening from father");
    }
}

public class MultipleInheritanceInterface {
    public static void main(String[] args) {
        Father father = new Child();
        Mother mother = new Child();

        father.gardening();
        mother.cooking();
    }
}
