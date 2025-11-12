class StaticVariableExample
 {
    	static String college = "Qis College";  // Static variable
   	 int rollNumber;                         // Instance variable
    	StaticVariableExample(int roll) 
{
        		rollNumber = roll;
   	 }

    	void display()
 {
        		System.out.println("Roll Number: " + rollNumber + ", College: " + college);
   	 }

   	 public static void main(String[] args) 
{
        		StaticVariableExample s1 = new StaticVariableExample(101);
        		StaticVariableExample s2 = new StaticVariableExample(102);
        		s1.display();
       		 s2.display();
 // Changing static variable
       		 StaticVariableExample.college = "XYZ College";
  s1.display();
       		 s2.display();
}
}
