package practice;

import java.util.Scanner;

public class prime {

	public static void main(String[] args) 
	//11.check the integer is prime or not 
	{
		Scanner sc=new Scanner(System.in);
		int n,count=0;
		System.out.println("enter a integer");
		n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println("Prime number");
		}
		else
		{
			System.out.println("Not a prime number");
		}
	}

}
