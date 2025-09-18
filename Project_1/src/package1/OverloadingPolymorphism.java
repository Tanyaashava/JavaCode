package package1;

import java.util.Scanner;

public class OverloadingPolymorphism 
{
	Scanner sc=new Scanner(System.in);
	double circle, triangle;
	int rectangle, square, r;
	
	public void Area()
	{
		System.out.println("Enter the radius");
		r=sc.nextInt();
		circle=3.14*r*r;
		System.out.println("Area of circle is : "+circle);
	}
	public void Area(int l, int b)
	{
		rectangle=l*b;
		System.out.println("Area of rectangle is: "+rectangle);
	}
	public void Area(int side)
	{
		square=side*side;
		System.out.println("Area of square is: "+square);
	}
	public void Area(int l, double h)
	{
		triangle=0.5*l*h;
		System.out.println("Area of triangle is: "+triangle);
	}
	public static void main(String args[])
	{
		OverloadingPolymorphism op=new OverloadingPolymorphism();
		op.Area();
		op.Area(4);
		op.Area(5, 3);
		op.Area(7, 3.5);
	}
}
