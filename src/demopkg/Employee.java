package demopkg;

public class Employee 
{
	   int empid;  // instance variable
	    String empname;
	    String qualification;
	    static String companyname="Luminar";  //static variable


	public static void main(String[] args) 
	{
		 Employee emp1=new Employee();
	        System.out.println(emp1.empid=101);
	        System.out.println(companyname);

	    }

	    public void salarycalc()
	    {
	        int bonus=10000; //local variable
	        //System.out.println(companyname);
	}

}
