package arrayandstring;

public class Areaofshapes
{

	public static void main(String[] args)
	{
	Areaofshapes ars=new Areaofshapes();
	ars.multi(5, 10, 15);
	ars.mult();
	int k=ars.mul();
	System.out.println("area of rectangle="+k);
	int f=ars.multip(8, 8);
	System.out.println("area of square="+f);
	}
    public void multi(int a,int b,int c)
    {
    	int area=a*b*c;
    	System.out.println("area of triangle="+area);
    }
	public void mult()
	{
		double h=3.14,i=6,j=6,n;
		n=h*i*j;
		System.out.println("area of circle="+n);
	}
	public int mul()
	{
		int d=12,m=11,k;
		k=d*m;
		return k;
	}
	public int multip(int s,int g)
	{
		int f=s*g;
		return f;
	}
	
}
