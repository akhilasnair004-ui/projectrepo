package oops;


class person
{
	String name;
	int age;
	
}
	
	class Student extends person
	{
		int studentid;
		
		public void displayStudent()
		{
			System.out.println("name:"+name);
			System.out.println("age:"+age);
			System.out.println("student_id:"+studentid);
		}
	}
	
	public class proboops 
	{
	public static void main(String[] args)
	{
		
Student ob=new Student();
ob.name="anu";
ob.age=20;
ob.studentid=101;
ob.displayStudent();
	}

}
