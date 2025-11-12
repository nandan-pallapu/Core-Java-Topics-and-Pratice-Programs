import java.util.Scanner;
public class ArithmeticOperations
 {
    	public static void main(String[] args)
	 {
        		Scanner sc = new Scanner(System.in);
	                   System.out.print("Enter first number: ");
       		 double num1 = sc.nextDouble();
		System.out.print("Enter second number: ");
      		 double num2 = sc.nextDouble();

        // Performing arithmetic operations
        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        double division = num1 / num2;
        double modulus = num1 % num2;

        System.out.println("\n--- Arithmetic Operations Result ---");
        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + difference);
        System.out.println("Multiplication: " + product);
        System.out.println("Division: " + division);
        System.out.println("Modulus: " + modulus);

    }
}
