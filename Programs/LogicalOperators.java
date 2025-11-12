import java.util.Scanner;
public class LogicalOperators
 {	
public static void main(String[] args)
 {
Scanner sc = new Scanner(System.in);
System.out.print("Enter first number: ");
        		int num1 = sc.nextInt();
System.out.print("Enter second number: ");
       		 int num2 = sc.nextInt();
System.out.println("\n--- Logical Operators Example ---");
// Logical AND (&&)
        		boolean andResult = (num1 > 0) && (num2 > 0);
        		System.out.println("(num1 > 0) && (num2 > 0): " + andResult);
// Logical OR (||)
boolean orResult = (num1 > 0) || (num2 > 0);
       		 System.out.println("(num1 > 0) || (num2 > 0): " + orResult);
// Logical NOT (!)
       		 boolean notResult = !(num1 > num2);
       		 System.out.println("!(num1 > num2): " + notResult);
    }
}
