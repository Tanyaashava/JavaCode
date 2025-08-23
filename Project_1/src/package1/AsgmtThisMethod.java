package package1;

public class AsgmtThisMethod 
{
	public void UserLocation()
	{
		this.Strength("Hard working", "Team player");
		System.out.println("I am situated in Noida ");
	}
	public void UserAge(int a)
	{
		this.UserAcademic("CBSE", "CBSE", "SRM", "NMIMS");
		System.out.println("I am  "+a +" years old");
	}
	public void Strength(String a, String b)
	{
		System.out.println("First strength is  "+a);
		System.out.println("Second strength is "+b);
	}
	public void UserFamilyMembers(String a, String b, String c )
	{
		this.UserAge(27);
		System.out.println("My Name is "+a);
		System.out.println("My Father name is "+b);
		System.out.println("My Mother name is "+c);
	}
	public void UserAcademic(String a, String b, String c, String d )
	{
		this.UserLocation();
		System.out.println("10th class done from "+a);
		System.out.println("12th class done from "+b);
		System.out.println("Graduation done from "+c);
		System.out.println("Post Graduation done from "+d);
	}
	public static void main(String args[])
	{
		AsgmtThisMethod as=new AsgmtThisMethod();
		as.UserFamilyMembers("Tanya", " Mr. Amit Ashava", "Mrs. Meenu Ashava");
	}
}
