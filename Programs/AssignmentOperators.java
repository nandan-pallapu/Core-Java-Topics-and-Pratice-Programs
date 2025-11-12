import java.util.Scanner;
public class AssignmentOperators
 {
    	public static void main(String[] args) 
	{
        		Scanner sc = new Scanner(System.in);
		 System.out.print("Enter an integer number: ");
      		  int num = sc.nextInt();
		  System.out.println("\n--- Assignment Operators Demo ---");

      		  // += operator
      		  int result = num;
      		  result += 5;
       		 System.out.println("After += 5 : " + result);

       		 // -= operator
        		result -= 3;
       		 System.out.println("After -= 3 : " + result);

        		// *= operator
       		 result *= 2;
        		System.out.println("After *= 2 : " + result);

       		 // /= operator
     		   result /= 4;
       		 System.out.println("After /= 4 : " + result);

        		// %= operator
      		  result %= 3;
      		  System.out.println("After %= 3 : " + result);

    }
}
