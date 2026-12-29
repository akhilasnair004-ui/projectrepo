package decisionpractice;

import java.util.Scanner;

public class voteeligibility {

	public static void main(String[] args) {
		System.out.println("Enter age");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		if(a>=18)
		{
			System.out.println("Eligible for voting");
		}
		else
		{
			System.out.println("Not eligible");
		}
	}

}
