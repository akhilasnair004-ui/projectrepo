package practice;

import java.util.Scanner;

public class averagevalue {

	public static void main(String[] args) 
	//7.average of 10 integer
	{
		System.out.println("enter integer");
		Scanner sc=new Scanner(System.in);
		int s=0;
		for(int i=1;i<=10;i++)
		{
			int a=sc.nextInt();
			s=s+a;
		}
		double avg=s/10.0;
		System.out.println("avg="+avg);
		
	}

}
