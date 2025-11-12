
public class SingleLevel {
    static class Animal {
        void sound() {
            System.out.println("Animal makes sound");
        }
    }

    static class Dog extends Animal {
        void bark() {
            System.out.println("Dog barks");
        }
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();  // from Animal
        d.bark();   // from Dog
    }
}
