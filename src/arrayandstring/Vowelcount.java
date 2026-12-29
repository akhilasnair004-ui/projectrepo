package arrayandstring;

import java.util.Scanner;

public class Vowelcount 
{

	public static void main(String[] args)
	{
	System.out.println("Enter a word");
	Scanner sc=new Scanner(System.in);
	String st=sc.next();		
	 Vowelcount c=new Vowelcount();
	 c.vowel(st);
	}
    public void vowel(String st)
    {
    	int count=0;
    	for(int i=0;i<st.length();i++)
    	{
    	if(st.charAt(i)=='a'||st.charAt(i)=='e'||st.charAt(i)=='o'||st.charAt(i)=='u')
    	{
    		count++;
    	}
    	}
    	
	System.out.println("vowelcount="+count);
    
    
	
}
}
