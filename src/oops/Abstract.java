package oops;
 abstract class phone
 {
	 abstract public void call();
	 abstract public void msg();
	 abstract public void camera();
	 
	 public void bluetooth()
	 {
		System.out.println("bluetooth"); 
	 }
 }

class samsung extends phone
{
	@Override 
	public void call()
	{
		System.out.println("samsung call");
	}
	@Override
	public void msg()
	{
		System.out.println("samsung msg");
	}
	@Override
	public void camera()
	{
		System.out.println("samsung camera");
	}
}

class Iphone extends phone
{
	@Override
	public void call()
	{
		System.out.println("Iphone call");
	}
	@Override
	public void msg()
	{
		System.out.println("iphone msg");
	}
	@Override
	public void camera()
	{
		System.out.println("iphone camera");
	}

}

public class Abstract {

	public static void main(String[] args) {
		
samsung ob=new samsung();
ob.call();
ob.msg();
ob.bluetooth();
	}

}
