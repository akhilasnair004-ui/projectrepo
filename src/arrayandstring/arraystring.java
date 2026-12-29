package arrayandstring;

import java.util.Scanner;

public class arraystring {

	public static void main(String[] args) {
		String[]ar=new String[5];
		System.out.println("enter name");
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=4;i++)
		{
			ar[i]=sc.next();
		}
		System.out.println("entered name=");
		for(int i=0;i<=4;i++)
		{
			System.out.println(ar[i]);
		}

	}

}
