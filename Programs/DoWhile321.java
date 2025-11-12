import java.util.Scanner;
public class DoWhile321
{
	public static void main(String args[])
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the 'N' value to  print the series of natural numbers  :");
			int n=sc.nextInt();
  			System.out.println("Series of N natural numbers using  dowhile loop :");
                        int i=1;
                        do
			{
				System.out.println(i);
				i++;
			} while(i<=n);
		}
}
