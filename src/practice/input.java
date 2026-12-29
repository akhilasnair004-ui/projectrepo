package practice;

public class input 
{

	public static void main(String[] args) 
	//5.reverse 
	{
		int a=12345;
		int rev=0;
		while(a>0)
		{
			int rem=a%10;
			rev=rev*10+rem;
		a=a/10;
		{
			System.out.println("reverse="+rev);
		}
			
		}
		

	}

}
