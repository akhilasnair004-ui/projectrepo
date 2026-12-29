package practice;

import java.util.Scanner;

public class multitable 
{

	public static void main(String[] args)
	{
		System.out.println("enter an integer");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		for (int i=1;i<=10;i++)
		{
			System.out.println(i + "*"+ a +"="+a*i);
		}
		}

}
