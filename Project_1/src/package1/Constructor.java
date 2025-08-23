package package1;

public class Constructor
{
	public Constructor() 
	{   
		System.out.println("Default Constructor");
	}
	public Constructor(int a) 
	{
		System.out.println("One Parameterized Constructor "+a);
	}
	public Constructor(int a, int b) 
	{
		this(1);
		int a1=a; int b1=b;
		System.out.println("Value of a1 is "+a);
		System.out.println("Value of b1 is "+b);
	}
	public void method1()
	{
		this.method2(20);
		System.out.println("Method 1 is called");
	}
	public void method2(int a)
	{
		System.out.println("Method 2 is called "+a);
	}
	public static void main(String args[])
	{ /*
		Constructor cs=new Constructor();
		Constructor ob=new Constructor(23,34);
		ob.method();  */
		Constructor ct=new Constructor(45,23);
		ct.method1();
	}
}
