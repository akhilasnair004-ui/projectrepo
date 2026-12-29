package controlstmnts;

public class reversewhile {

	public static void main(String[] args) {
		int i=1234,rev=0,temp=i;
		while(i>0)   //1234>0 
		{
		int rem=i%10;  //1234%10=4  ,123%10=3...
		rev=rev*10+rem;  //0*10+4=4 ,4*10=3=43...
		i=i/10;	        //1234/10=123,123/10=12...
		
		}
		
		{
			System.out.println("reverse="+rev);
			
			if(i==temp)
			{
			System.out.println("paliandrome");
		}
		
			else
			{
				System.out.println("not paliandrome");
			}
				
		}
	}

}
