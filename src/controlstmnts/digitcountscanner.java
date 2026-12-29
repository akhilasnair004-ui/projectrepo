package controlstmnts;

import java.util.Scanner;

public class digitcountscanner {

	public static void main(String[] args) {
		System.out.println("enter a no");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int count=0;
		while(a>0)
		{
		a=a/10;
			count++;
		}
		System.out.println("count="+count);
	}

}
