package demopkg;

public class prob {

	public static void main(String[] args) 
	{
		//swap without variable
		int a=20;
		int b=30;
		b-=a;
		System.out.println("value of a="+(a+=b));
		System.out.println("value of b="+(a-=b));

	}

}
