package decisionpractice;

import java.util.Scanner;

public class multiple {

	public static void main(String[] args) {
		System.out.println("enter a numb:");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		if(a%3==0 || a%7==0)
		{
			System.out.println("multiple of 3 or 7");
		}
		else
		{
			System.out.println("not a multiple");
		}
	}

}
