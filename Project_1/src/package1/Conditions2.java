package package1;

import java.util.Scanner;

public class Conditions2 
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int a;
		System.out.println("Enter the value of a");
		a=sc.nextInt();
		if(a==2)
		{
			System.out.println("value of a is :"+a);
		}
		else
		{
			System.out.println("Value of a is not 2");
		}
	}
}
