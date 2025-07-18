package package1;

public class AssignmentQ1 
{
	public int sum(int a, int b)
	{
		int c= a+b;
		System.out.println("Sum of two digit is:" +c);
		return c;
	}
	public int sub(int a, int b)
	{
		int c= a-b;
		System.out.println("Sub of two digit is:" +c);
		return c;
	}
	public int mul(int a, int b)
	{
		int c= a*b;
		System.out.println("Mul of two digit is:" +c);
		return c;
	}
	public int div(int a, int b)
	{
		int c= a/b;
		System.out.println("Div of two digit is:" +c);
		return c;
	}
	
	public static void main(String args[])
	{
		AssignmentQ1 Q1=new AssignmentQ1();
		int sum1=Q1.sum(10, 2);
		int sum2=Q1.sum(sum1, 2);
		int sub=Q1.sub(sum2, 2);
		int mul=Q1.mul(sub,2);
		System.out.println("Final result of Question 1 is: " + mul);
		
		AssignmentQ1 Q2=new AssignmentQ1();
	    int div=Q1.div(10, 2);
		int sub1=Q1.sub(div, 2);
		int add=Q1.sum(sub1, 2);
		int sub2=Q1.sub(add, 2);
		int mul1=Q1.mul(sub2, 2);
		System.out.println("Final result of Question 2 is: " + mul1);
	}

}
