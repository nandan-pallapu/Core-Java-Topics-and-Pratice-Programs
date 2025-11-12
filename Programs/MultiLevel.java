// MultiLevel.java
public class MultiLevel {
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

    static class Puppy extends Dog {
        void weep() {
            System.out.println("Puppy weeps");
        }
    }

    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.sound();  // from Animal
        p.bark();   // from Dog
        p.weep();   // from Puppy
    }
}
