package decisionpractice;

import java.util.Scanner;

public class divisible {

	public static void main(String[] args) {
		System.out.println("enter a numb");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		if(n%5==0 && n%11==0)
		{
			System.out.println("divisible by 5 and 11");	
		}
		
		else
		{
			System.out.println("not divisible");
		}
	}

}
