public class Demo456 {

    // Base class
    static class Animal {
        void eat() {
            System.out.println("Animal eats food");
        }
    }

    // Single Inheritance
    static class Dog extends Animal {
        void bark() {
            System.out.println("Dog barks");
        }
    }

    // Multilevel Inheritance
    static class Puppy extends Dog {
        void weep() {
            System.out.println("Puppy weeps");
        }
    }

    public static void main(String[] args) {
        // Single Inheritance Example
        System.out.println("Single Inheritance:");
        Dog d = new Dog();
        d.eat();   // Inherited from Animal
        d.bark();  // Own method

        // Multilevel Inheritance Example
        System.out.println("\nMultilevel Inheritance:");
        Puppy p = new Puppy();
        p.eat();   // Inherited from Animal
        p.bark();  // Inherited from Dog
        p.weep();  // Own method
    }
}
