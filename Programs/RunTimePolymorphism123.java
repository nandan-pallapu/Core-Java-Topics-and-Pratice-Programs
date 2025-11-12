// File: RunTimePolymorphism.java

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}

public class RunTimePolymorphism123 {
    public static void main(String[] args) {
        Animal a;

        a = new Dog();   // Upcasting
        a.sound();       // Dog's implementation

        a = new Cat();   // Upcasting
        a.sound();       // Cat's implementation
    }
}
