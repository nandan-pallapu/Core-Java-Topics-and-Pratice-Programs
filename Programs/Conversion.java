public class Conversion
{
	public static void main(String args[])
{
	char[] charArray = {'N', 'A', 'N', 'D', 'U'};
StringBuilder sb = new StringBuilder();
for(char c : charArray) 
{
   		 sb.append(c);
}

String str = sb.toString();
System.out.println(str);
}
}
