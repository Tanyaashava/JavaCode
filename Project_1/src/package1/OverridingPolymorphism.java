package package1;

public class OverridingPolymorphism extends Arithmetic
{
	double d; 
	public int z;
	public void divide(int add)
	{
		d=add/2;
	    System.out.println("Divide result is: "+d);
	}
	public int sub(int x, int y)
	{
		z=y-x-2;
		System.out.println("sub of two digit is:" +z);
		return z;
	}
	public void finalresult()
	{
		double fr=z+d;
		System.out.println("Final Result is :" +fr);
	}
	
	public static void main(String args[])
	{
		OverridingPolymorphism op=new OverridingPolymorphism();
		int ans=op.sum(7, 3);
		op.divide(ans);
		op.sub(4, 8);
		op.finalresult();
	}
}
