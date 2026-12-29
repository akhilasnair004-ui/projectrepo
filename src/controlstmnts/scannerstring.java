package controlstmnts;

import java.util.Scanner;

public class scannerstring {

	public static void main(String[] args) {
		System.out.println("enter a string");
		Scanner sc=new Scanner(System.in);
		String st=sc.next();
		System.out.println(st);
		System.out.println("string with space");
		sc.nextLine();
		String s=sc.nextLine();
		System.out.println(s);
		
		System.out.println("enter a character");
		char c=sc.next().charAt(0);
		System.out.println(c);
	}

}
