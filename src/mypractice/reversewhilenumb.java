package mypractice;

public class reversewhilenumb {

	public static void main(String[] args) {
		int a=6789,rev=0,temp=a;
		while (a>0)
		{
			 int rem=a%10;
			rev=rev*10+rem;
			a=a/10;
			
		}
		System.out.println("reverse="+rev);
		
		
		
	}

}
