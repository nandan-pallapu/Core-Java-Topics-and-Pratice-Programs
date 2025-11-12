public class StringToCharArray 
{
    public static void main(String[] args) 
	{
        	String s1 = "surge";
        	char[] charArray = s1.toCharArray();
        	System.out.println("Character array:");
        	for (char c : charArray) 
		{
 	           	System.out.print(c + " ");
	        }
	}
}