public class Student 
{

    // Method with return type and no parameters
    String getCollegeName() {
        return "Qis Engineering College";
    }

    public static void main(String[] args) {
        Student s = new Student();

        String college = s.getCollegeName(); // Method returns a value
        System.out.println(" With Return tupe without passing parameters College Name: " + college);
    }
}
