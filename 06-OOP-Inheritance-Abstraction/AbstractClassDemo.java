// Abstract class and method implementation
abstract class Animal {
    abstract void sound();
    abstract void eat();
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    @Override
    void eat() {
        System.out.println("Dog eats meat");
    }
}

public class AbstractClassDemo {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.sound();
        dog.eat();
    }
}
