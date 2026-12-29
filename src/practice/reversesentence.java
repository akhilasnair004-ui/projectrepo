package practice;

public class reversesentence {

	public static void main(String[] args)
	{
	//4.reverse the sentence
		String s="Testing Training Centre";
		String[] w=s.split(" ");
		String ans="";
		for(int i=w.length-1;i>=0;i--)
		
		{
			ans=ans+ w[i]+" ";
		}
		System.out.println("word="+s);
		System.out.println("reverse="+ans.trim());

	}

}
