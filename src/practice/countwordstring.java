package practice;

public class countwordstring {

	public static void main(String[] args)
	{//10.count all words in a string
		String s="hello welcome to luminar";
		String[] words=s.split("\\s+");//split string whereever there are one or more spaces or 
		                                  //whitespace or character
		System.out.println("total words="+words.length);

	}

}
