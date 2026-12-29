package oops;

class car
{
	public void start()
	{
		System.out.println("car start");
	}
	public void speedlimit()
	{
		System.out.println("speedlimit of car");
	}
	public void colour()
	{
		System.out.println("car colour");
	}
}
class kia extends car
{
	@Override
	public void colour()
	{
		super.colour();
	}
	@Override
	public void speedlimit()
	{
		super.speedlimit();
		System.out.println("kia speedlimit");
	}
}
public class overridingmethod
{
	public static void main(String[] args) 
	{
		kia ob=new kia();
		ob.speedlimit();
		ob.start();
		
	}

}
