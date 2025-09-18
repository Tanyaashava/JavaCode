package package1;
import java.util.Scanner;
import Package2.StudentRecords;          // Is-A Relationship (Inheritance)
import Package2.studentInfo;

public class Inheritance extends studentInfo 
//StudentRecords -> StudentInfo ->Inheritance
{	
	Scanner sc=new Scanner(System.in);
	int eng[]=new int[6];
	int maths[]=new int[6];
	int hindi[]=new int[6];
	
	public void EngMarks()
	{
		System.out.println("Enter the marks of English of all students");
		for (int i=0; i<eng.length; i++)
		{
			eng[i]=sc.nextInt();
		}
	}
	public void HindiMarks()
	{
		System.out.println("Enter the marks of Hindi of all students");
		for (int i=0; i<eng.length; i++)
		{
			hindi[i]=sc.nextInt();
		}
	}
	public void MathsMarks()
	{
		System.out.println("Enter the marks of Maths of all students");
		for (int i=0; i<eng.length; i++)
		{
			maths[i]=sc.nextInt();
		}
	}
	public void StudentData()
	{
		for(int i=0; i<names.length; i++)
		{	
			System.out.println(names[i]+ " "+ a[i]+" " + eng[i]+" " + hindi[i]+" " + maths[i]);
		}	
	}
	public static void main(String args[])
	{
		Inheritance in=new Inheritance();
		in.EngMarks();
		in.HindiMarks();
		in.MathsMarks();
		in.Names();
		in.TotalAttaindance();
		in.Age();
		in.MobileNo();
		in.RollNo();
		in.DateOfBirth();
		in.StudentData();
		in.StudentDetailsDisplay();
	}
}
