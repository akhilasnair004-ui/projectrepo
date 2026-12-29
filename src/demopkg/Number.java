package demopkg;

public class Number {

	public static void main(String[] args)
	{
		//check 23=45
		int a=23;
		int b=45;
		System.out.println(a==b);
		
		//check a<50 and a<b
		int c=55;
		int d=70;
		String s=a<50 && a<b?"true":"false";
		System.out.println(s);
       
	}

}
