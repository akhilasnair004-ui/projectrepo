package decisionpractice;

import java.util.Scanner;

public class characterupperlower {

	public static void main(String[] args) {
		System.out.println("enter a character");
		Scanner sc=new Scanner(System.in);
		char c=sc.next().charAt(0);
		if(c>='A' && c<='Z')
		{
			System.out.println("Uppercase");
		}
		else if(c>='a' && c<='z')
		{
			System.out.println("lowecase");
		}
		else if(c>='0' && c<='9')
		{
			System.out.println("digit");
		}
		else
		{
			System.out.println("none");
		}
	}

}
