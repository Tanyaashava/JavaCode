package Package2;
import java.util.Scanner;

public class studentInfo extends StudentRecords
{
	Scanner sc=new Scanner(System.in);
	public int age[]=new int[6];
	public int rollno[]=new int[6];
	public int dob[]=new int[6];
	public String mob[]=new String[6];
	public void Age()
	{
		System.out.println("Enter the age of all students");
		for(int i=0; i<age.length; i++)
		{
			age[i]=sc.nextInt();
		}
	}
	public void RollNo()
	{
		System.out.println("Enter the Roll No. of all students");
		for(int i=0; i<rollno.length; i++)
		{
			rollno[i]=sc.nextInt();
		}
	}
	public void MobileNo()
	{
		System.out.println("Enter the Mobile No. of all students");
		for(int i=0; i<mob.length; i++)
		{
			mob[i]=sc.nextLine();
		}
	}
	public void DateOfBirth()
	{
		System.out.println("Enter the Date of Birth of all students");
		for(int i=0; i<dob.length; i++)
		{
			dob[i]=sc.nextInt();
		}
	}
	public void StudentDetailsDisplay()
	{
		for(int i=0; i<names.length; i++)
		{
			System.out.println(rollno[i]+" " +names[i]+ " "+ a[i]+" " +dob[i]+ " "+ mob[i]);
		}
	}
	public static void main(String args[])
	{
		studentInfo st=new studentInfo();
		st.Age();
		st.RollNo();
		st.MobileNo();
		st.DateOfBirth();
		st.Names();
		st.TotalAttaindance();
		st.StudentDetailsDisplay();
		
	}
}
