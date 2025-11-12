class Student
 {
    String name = "John";
    int rollNo = 101;
}
public class NewOperator 
{
    	public static void main(String[] args) 
{
        		// Using new operator to create object
        		Student s = new Student();
// Accessing variables directly
        		System.out.println("Student Name: " + s.name);
        		System.out.println("Roll Number: " + s.rollNo);
    	}
}
