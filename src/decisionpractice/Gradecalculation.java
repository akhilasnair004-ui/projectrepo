package decisionpractice;

import java.util.Scanner;
//calculate grade
public class Gradecalculation {

	public static void main(String[] args) {
		System.out.println("enter mark");
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		if (m>=90)
		{
			System.out.println("A+");
		}
		else if(m>=85)
		{
			System.out.println("A");
		}
		else if(m>=80)
		{
		System.out.println("B+");	
		}
		else if(m>=70)
		{
			System.out.println("B");
		}
		else if(m>=60)
		{
			System.out.println("C");
		}
		else if(m>=50)
		{
			System.out.println("D");
		}
		else if(m>=40)
		{
			System.out.println("E");
		}
		else
		{
			System.out.println("fail");
		}
	}

}
