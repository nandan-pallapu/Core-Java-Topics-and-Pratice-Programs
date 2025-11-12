public class RunTimePolymorphism {
    public static void main(String[] args) {
        Animal a;

        a = new Dog();   // Reference is Animal, object is Dog
        a.sound();       // Output: Dog barks

        a = new Cat();   // Reference is Animal, object is Cat
        a.sound();       // Output: Cat meows
    }
}