package decisionpractice;

import java.util.Scanner;

public class positiveornegative {

	public static void main(String[] args) {
	System.out.println("enter numb=");
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	if(n>0)
	{
		System.out.println("positive");
	}
	else
	{
		System.out.println("negative");
	}

	}

}
