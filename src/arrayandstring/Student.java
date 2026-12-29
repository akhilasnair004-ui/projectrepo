package arrayandstring;

public class Student//constructor name should be classname
{
  int stid;
  int stage;
  String stname;
  String qualification;
  
  public Student(int stid,int stage,String stname,String qualification)
  {
	  this.stid=stid;
	  this.stage=stage;
	  this.stname=stname;
	  this.qualification=qualification;
  }
	public void display()
	{
		System.out.println("student id="+stid);
		System.out.println("student age="+stage);
		System.out.println("student name="+stname);
		System.out.println("student qualification="+qualification);
	}
	
	public static void main(String[] args) 
	{
		Student st=new Student(101,22,"akhila","BSc");
		st.display();
		Student st1=new Student(102,24,"Revathy","Btech");
		st1.display();
		
		
		
		
		
	}

}
