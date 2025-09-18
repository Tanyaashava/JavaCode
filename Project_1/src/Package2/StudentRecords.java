package Package2;
import java.util.Scanner;
public class StudentRecords 
{
	Scanner sc=new Scanner(System.in);
	public String[] names = new String[6];
	public int a[]= new int[6];
	
	public void Names()
	{
		System.out.println("Enter student names: ");
		for(int i=0; i<names.length; i++)
		{
			names[i]=sc.nextLine();
		}
	}	
	public void TotalAttaindance()
	{
		System.out.println("Enter the total attaindance of all student");
		for(int i=0; i<names.length; i++)
		{
			a[i]=sc.nextInt();
		}
	}
/*	public static void main(String args[])
	{
		StudentRecords sr=new StudentRecords();
		sr.Names();
		sr.TotalAttaindance();
	}
*/
}	
