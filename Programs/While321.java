import java.util.Scanner;
public class While321
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the 'N' value to  print the series of natural numbers  :");
		int n=sc.nextInt();
  		System.out.println("Series of N natural numbers using while loop:");
                int i=1;
                while (i<=n)
		{
			System.out.println(i);
			i++;
		}
	}
}
