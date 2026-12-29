package arrayandstring;

public class methods
{

	public static void main(String[] args)
	{
	methods obj=new methods();
	obj.add();
	int c=obj.sub();
	System.out.println("sub="+c);//given to return the value
	obj.multi(21, 90);
	double div=obj.div(45, 5);
	System.out.println("div="+div);
			
		
	}
    //1.Methods without returntype and without parameters,void is given for without returntype
	public void add()
	{
		int a=30,b=90,c;
		c=a+b;
		System.out.println(c);
	}
	//2.methods with returntype and without parameters
	public int sub()
	{
		int a=80,b=75,c;
		c=a-b;
		return c;
	}
	//3.methods without returntype and with parameters
	public void multi(int a,int b)
	{
		int c=a*b;
		System.out.println("multi="+c);
	}
	//4.methods with returntype and with parameter
	public double div(double a,double b)
	{
		double div=a/b;
		return div;
	}
}
