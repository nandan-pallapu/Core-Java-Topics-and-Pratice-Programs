import java.util.Scanner;
public class Array123
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
System.out.println("enter size of array:");
int n=sc.nextInt();    //size of the array
int arr[] = new int[n];    //array intilization
for(int i=0;i<n;i++)
{
    System.out.println("enter element "+(i+1)+":");
 	arr[i]=sc.nextInt();
}
System.out.println("elements present in array:");
for(int i=0;i<n;i++)
{
	System.out.println(arr[i]);
}
}
}

