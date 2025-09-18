package Package2;

public class calculation extends StudentRecords   //StudentRecords -> Calculation
{												 //				   -> studentInfo
	double  per[]=new double[6];
	int sum[]=new int[6];
	int d[]=new int [6];
	int b[]=new int [6]; 
	int c[]=new int[6];
	public void percentage()
	{  		
	    for(int i=0; i<names.length; i++)
	    {	
	    	per[i]=(sum[i]/300.0)*100;
	    }
	}
	public void Add()
	{
		for(int i=0; i<names.length; i++)
	    {	 
			  System.out.println("Enter the value of d");
			  d[i]=sc.nextInt();
			  System.out.println("Enter the value of b");
			  b[i]=sc.nextInt();
			  System.out.println("Enter the value of c");
			  c[i]=sc.nextInt();
			  sum[i]=d[i]+b[i]+c[i];
	    }
	}
	public void DisplayResult()
	{
		for(int i=0; i<names.length; i++)
		{
			System.out.println(names[i]+ " " + a[i] + " " + sum[i]+ " "+per[i]);
		}
	}
	public static void main(String args[])
	{
		calculation cl= new calculation();
		cl.Add();
		cl.percentage();
		cl.Names();
		cl.TotalAttaindance();
		cl.DisplayResult();
	}
}
