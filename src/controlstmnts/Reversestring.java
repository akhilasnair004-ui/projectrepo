package controlstmnts;

import java.util.Scanner;

public class Reversestring {

	public static void main(String[] args) {
		System.out.println("enter a string");
		Scanner sc=new Scanner(System.in);
		String st=sc.next();
		String rev=""; //for reverse string
		for(int i=st.length()-1;i>=0;i--)//decrement for reverse
		{
			rev=rev+st.charAt(i);
		}
		System.out.println(rev);
	}

}
