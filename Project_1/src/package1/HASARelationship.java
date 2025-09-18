package package1;

import java.util.Scanner;

import Package2.CarInfo;

public class HASARelationship 
{
	Scanner sc=new Scanner(System.in);
	String car[]=new String[4];
	public void CarNames()
	{
		System.out.println("Enter the names:");
		for(int i=0; i<car.length; i++)
		{
			car[i]=sc.nextLine();
		}
	}
	public static void main(String args[])
	{
		HASARelationship hr=new HASARelationship();
		hr.CarNames();
		CarInfo ci=new CarInfo();
		ci.CarColor();
		ci.CarSpeed();
	}
}
