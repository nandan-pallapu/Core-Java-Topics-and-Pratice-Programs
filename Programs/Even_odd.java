import java.util.Scanner;
public class Even_odd
{
  	public static void main(String args[])
  	{
 		Scanner obj =new Scanner(System.in);
        System.out.println("Enter number:");
  		int a=obj.nextInt();
		if(a%2==0)
		{
			System.out.println("given number is even");
		}
		else
		{
			System.out.println("given number is odd");
		}

	}
} 
