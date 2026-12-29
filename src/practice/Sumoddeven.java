package practice;

import java.util.Scanner;

public class Sumoddeven 
{

	public static void main(String[] args)
	//6.sum of odd and even
	{
		System.out.println("numbers");
		int evens=0,odds=0;
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			System.out.println("enter numbers");
			int num=sc.nextInt();
			if(num %2==0)
				evens+=num;
				else
					odds+=num;
				
			}
		System.out.println("Even sum="+evens);
		System.out.println("odd sum="+odds);
		
		

	}

}
