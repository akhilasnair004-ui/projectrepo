package arrayandstring;

import java.util.Scanner;

public class sumarray {

	public static void main(String[] args) {
		int[]ar=new int[3];
		int sum=0;
		System.out.println("enter value");
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=2;i++)
		{
			ar[i]=sc.nextInt();
			sum=sum+ar[i];
		}
		System.out.println("sum="+sum);
		
	}

}
