abstract class Animal {
    abstract void sound();  // abstract method (no body)

    void sleep() {
        System.out.println("Animal sleeps");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

public class AbstractionExample1 {
    public static void main(String[] args) {
        Animal a = new Dog();  // Upcasting
        a.sound();             // Dog's implementation
        a.sleep();             // From abstract class
    }
}
