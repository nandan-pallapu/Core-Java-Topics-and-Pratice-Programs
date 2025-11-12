import java.util.Scanner;
public class For_Loop
{
	public static void main(String args[])
	  {
               Scanner sc=new Scanner(System.in);
               System.out.println("Enter the 'N' value to  print the series of natural numbers :");
               int n=sc.nextInt();
               System.out.println("Series of N natural numbers:");
               for(int i=1;i<=n;i++)
		{
			System.out.println(i);
		}
		
       	  }
}
