public class CompileTimePolymorphism 
{

    void show()
	 {
        		System.out.println("No parameters");
   	 }

    void show(String name)
 	{
       		 System.out.println("Hello, " + name);
    	}	

    void show(int a, int b) 
	{
       		System.out.println("Sum: " + (a + b));
    	}

    public static void main(String[] args)
 {
        CompileTimePolymorphism obj = new CompileTimePolymorphism();
        obj.show();               // No parameters
        obj.show("Nandan");       // String parameter
        obj.show(10, 20);         // Two int parameters
    }
}
