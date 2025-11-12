public class Student321{

    String name;
    int age;

    // Parameterized constructor
    Student321(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Student321 s1 = new Student321("Nandan", 21);
        s1.display();
    }
}
