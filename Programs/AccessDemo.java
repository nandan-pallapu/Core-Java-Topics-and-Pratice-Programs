

// Class with members of all access types
public class AccessDemo 
{
    
    public String publicVar = "Public Variable";
    private String privateVar = "Private Variable";
    protected String protectedVar = "Protected Variable";
    String defaultVar = "Default Variable";  // no modifier = default

    public void publicMethod()
	 {
        	System.out.println("Public Method");
    }

    private void privateMethod()
	 {
        	System.out.println("Private Method");
    }

    protected void protectedMethod() 
	{
        	System.out.println("Protected Method");
    }

    void defaultMethod() 
	{
        System.out.println("Default Method");
    }

    // Same class access: All are accessible
    public static void main(String[] args)
 {
        AccessDemo obj = new AccessDemo();

        System.out.println(obj.publicVar);
        System.out.println(obj.privateVar);
        System.out.println(obj.protectedVar);
        System.out.println(obj.defaultVar);

        obj.publicMethod();
        obj.privateMethod();
        obj.protectedMethod();
        obj.defaultMethod();
    }
}
