package controlstmnts;

import java.util.Scanner;

public class modifycalscanner 
{

	public static void main(String[] args) 
	{
		System.out.println("enter 2 no's");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("enter your choice");
		char c=sc.next().charAt(0);
		 char ch;
		 do
		 {
			 
			System.out.println("do you want to continue? Y/N");
			ch=sc.next().charAt(0); 
		 }
		 while (c=='y'||c=='Y');
		 
}
}