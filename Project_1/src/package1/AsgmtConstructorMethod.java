package package1;

public class AsgmtConstructorMethod 
{   
	public AsgmtConstructorMethod()
	{
		this(3,3,3);
		int c= 2*2;
		System.out.println("Multiplication of 2*2= "+c);
	}
	public AsgmtConstructorMethod(int a)
	{
		this();
		int c= a+2;
		System.out.println("Called One Parameterized Constructor and sum is "+c);
	}
	public AsgmtConstructorMethod(int a,int b)
	{
		this(4,4,4,4);
		int c= a+b;
		System.out.println("Called Two Parameterized Constructor and sum is "+c);
	}
	public AsgmtConstructorMethod(int a, int b, int c)
	{
		int d= a+b+c;
		System.out.println("Called Three Parameterized Constructor and sum is "+d);
	}
	public AsgmtConstructorMethod(int a, int b, int c, int d)
	{
		this(1);
		int e= a+b+c+d;
		System.out.println("Called Four Parameterized Constructor and sum is "+e);
	}
	public static void main (String args[])
	{
		AsgmtConstructorMethod as=new AsgmtConstructorMethod(2,2);
	}
}
