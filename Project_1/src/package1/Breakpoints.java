package package1;

public class Breakpoints 
{
	int a;
	public void m1()
	{
		System.out.println("First line");
	}
	public void m2()
	{
		System.out.println("Second line");
	}
	public static void main(String args[])

	{
		Breakpoints bp=new Breakpoints();
		System.out.println("main method");
		System.out.println("second line of main method");
		bp.m1();
		bp.m2();
		bp.a= 120;
		System.out.println("value="+bp.a);
		System.out.println("Final line of main method");
	}
}
