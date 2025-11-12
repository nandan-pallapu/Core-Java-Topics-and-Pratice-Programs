import java.util.Scanner;
public class Two_d_arr
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
System.out.println("enter rows of array:");
int r=sc.nextInt();    
System.out.println("enter columns of array:");
int c=sc.nextInt();    
int arr[][] = new int[r][c];    
for(int i=0;i<r;i++)
{
	for(int j=0;j<c;j++)
	{
		arr[i][j]=sc.nextInt();
}
}
System.out.println("displaying two dimension array:");
for(int i=0;i<r;i++)
{
	for(int j=0;j<c;j++)
	{
		System.out.print(arr[i][j]+" ");
}
System.out.println("");
}

}
}
