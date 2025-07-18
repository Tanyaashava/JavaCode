package package1;

public class Student
{
	//{ }indicate the boundary of the class (body of the class)
	// complete code we will write in the body of the class
	int age, rollNo; // declare a variable here datatype variable
	public void study()
	{
		System.out.println("Welcome to all of you");
	}
	public void play()
	{
		System.out.println("I want to play cricket");
	}
	public static void main(String args[]) // main method will given by java
	{  
		// first object create
		Student amit=new Student();
		amit.study();// calling the method
		amit.play();
		amit.age= 30;
		amit.rollNo=10;
		System.out.println("age is :"+amit.age);
		System.out.println("rollNo. is :"+amit.rollNo);
		
		// second object create
		Student st=new Student();
		st.age= 35;
		st.rollNo=11;
		System.out.println("age is :"+st.age);
		System.out.println("rollNo. is :"+st.rollNo);

    //  System.out.println("Main method will execute");	
	}
}
