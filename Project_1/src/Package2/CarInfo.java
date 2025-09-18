package Package2;

import java.util.Scanner;

public class CarInfo 
{
	Scanner sc=new Scanner(System.in);
	public String color[]=new String[4];
	public String speed[]=new String[4];

	public void CarColor()
	{
		System.out.println("Enter the colour of the cars");
		for(int i=0; i<color.length; i++)
		{
			color[i]=sc.nextLine();
		}
	}
	public void CarSpeed()
	{
		System.out.println("Enter the speed of the cars");
		for(int i=0; i<color.length; i++)
		{
			speed[i]=sc.nextLine();
		}
	}
}
