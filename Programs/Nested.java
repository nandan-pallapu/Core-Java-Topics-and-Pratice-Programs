import java.util.Scanner;
public class Nested
{
  	public static void main(String args[])
  	{
 		Scanner obj =new Scanner(System.in);
                System.out.println("Enter number:");
  		int a=obj.nextInt();
		if(a>0)
		{
			if(a%2==0)
			{
				System.out.println("given number is positive and even");
			}
		}
	}
}
