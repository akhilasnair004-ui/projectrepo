package practice;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) 
	//9.Fibonacci series
	{
		Scanner sc=new Scanner(System.in);
		int n,first=0,second=1;
		System.out.println("numbers");
		n=sc.nextInt();
		System.out.println("Fibonacci series");
		for(int i=1;i<=n;i++)
		{
			System.out.print(" "+first);
			int next=first+second;
			first=second;
			second=next;
		}
	}

}
