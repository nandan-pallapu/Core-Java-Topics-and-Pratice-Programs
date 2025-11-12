public class Demo 
{
    public static void main(String[] args) 
   {
        // Single Inheritance Example
        System.out.println("Single Inheritance:");
        Dog d = new Dog();
        d.eat();   // inherited from Animal
        d.bark();  // from Dog

        // Multilevel Inheritance Example
        System.out.println("\nMultilevel Inheritance:");
        Puppy p = new Puppy();
        p.eat();   // inherited from Animal
        p.bark();  // inherited from Dog
        p.weep();  // from Puppy
    }
}
