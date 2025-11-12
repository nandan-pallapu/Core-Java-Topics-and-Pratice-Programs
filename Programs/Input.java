//Date:23/6/2025

//::::::::::::::Scanner class to take input from keyboard:::::::::::
//            ::::::::::::::Integer Input::::::::::::::::
import java.util.Scanner;
public class Input
{
  public static void main(String args[])
  {
 	Scanner obj =new Scanner(System.in);
  	int a=obj.nextInt();  
	int b=obj.nextInt();
	System.out.println("interger input taken from keybord using scanner class: "+a+","+b);
  }
}