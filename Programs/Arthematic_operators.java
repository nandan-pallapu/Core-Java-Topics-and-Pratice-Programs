import java.util.Scanner;
public class Arthematic_operators
{
	public static void main(String args[])
	{
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter a value:");
		int a=obj.nextInt();
		System.out.println("Enter b value:");
		int b=obj.nextInt();
		System.out.println("Addition:"+(a+b));
		System.out.println("Subtraction:"+(a-b));
		System.out.println("Multiplication:"+(a*b));
		System.out.println("Division:"+(a/b));
		System.out.println("Modulus:"+(a%b));
	}
}