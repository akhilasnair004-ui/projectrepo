package arrayandstring;

import java.util.Scanner;

public class numbarray {

	public static void main(String[] args) {
		int[]ar=new int[4];
		ar[0]=65;
		System.out.println(ar[0]);
		System.out.println("enter a number");
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=3;i++)
		{
			ar[i]=sc.nextInt();
		}
		System.out.println("entered number=");
		for(int i=0;i<=3;i++)
		{
			System.out.println(ar[i]);
		}
	}

}
