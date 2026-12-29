package decisionpractice;

import java.util.Scanner;

public class teenager {

	public static void main(String[] args) {
		System.out.println("enter age:");
		Scanner sc =new Scanner(System.in);
		int a=sc.nextInt();
		if(a>=13 && a<=18)
		{
			System.out.println("Teenager");
		}
		else
		{
			System.out.println("Not a teenager");
		}
	}

}
