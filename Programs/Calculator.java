public class Calculator 
{

    // Method with return type and parameters
    int add(int a, int b)
	 {
       	 int result = a + b;
       	 return result;
    }

    public static void main(String[] args)
	 {
        	Calculator calc = new Calculator();

      	  int sum = calc.add(10, 20);              // Calling method with parameters
        	System.out.println("Sum with parameeter (10,20): " + sum); // Output: Sum: 30
    }
}
