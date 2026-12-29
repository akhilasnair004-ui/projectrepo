package controlstmnts;

import java.util.Scanner;

public class calculator {

	public static void main(String[] args) {
		int a=8,b=4;
		char p='+';
		switch(p)
		{
		case '+':System.out.println("add="+(a+b));
		break;
		case'-':System.out.println("sub="+(a-b));
		break;
		case'*':System.out.println("mult="+(a*b));
		break;
		case'/':System.out.println("div="+(a/b));
		break;
		default:System.out.println("ivalid");
		}
		System.out.println("enter 2 no's");//MODIFY CAL USING SCANNER
		Scanner sc=new Scanner(System.in);
		int V=sc.nextInt();
		int H=sc.nextInt();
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
