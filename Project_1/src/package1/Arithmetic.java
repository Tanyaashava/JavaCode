package package1;

public class Arithmetic
{ 
	protected int c;
	public int sum(int a, int b)
	{
		c=a+b;
		System.out.println("sum of two digit is:" +c);
		return c;
	}
	public int sub(int x, int y)
	{
		int z=x-y;
		System.out.println("sub of two digit is:" +z);
		return z;
	}
	public int mul(int a1, int b1)
	{
		int c1=a1*b1;
		System.out.println("Final result is:" +c1);
		return c1;
	}
	
	public static void main(String args[])
	{
		/*
		Arithmetic ar=new Arithmetic();
		int sumresult=ar.sum(10,2);
		int subresult=ar.sub(10,2);
		ar.mul(sumresult, subresult);
		*/
		Arithmetic ar=new Arithmetic();
		//ar.sum(10,2);
		//ar.sub(10,2);
		ar.mul(ar.sum(10,2), ar.sub(10,2));
		
	}

}
