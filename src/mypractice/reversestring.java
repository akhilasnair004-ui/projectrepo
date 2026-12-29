package mypractice;

import java.util.Scanner;

public class reversestring {

	public static void main(String[] args) {
		System.out.println("Enter a WORD");
		Scanner sc=new Scanner(System.in);
		String st=sc.next();
		String rev="";
		for(int i=st.length()-1;i>=0;i--)
		{
			rev=rev+st.charAt(i);
		}
		System.out.println("reverse="+rev);
	
	}
}
