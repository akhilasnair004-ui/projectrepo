package decisionpractice;

import java.util.Scanner;

public class equalornot {

	public static void main(String[] args) {
		System.out.println("enter 2 numb:");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		if(a==b)
		{
			System.out.println("equal");
		}
		else
		{
			
			System.out.println("not equal");
		}

	}

}
