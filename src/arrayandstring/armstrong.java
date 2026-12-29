package arrayandstring;

import java.util.Scanner;

public class armstrong {

	public static void main(String[] args) {
		System.out.println("enter 3 number");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int temp=n;
		while(n>0)
		{
			int rem=n%10;
			sum=sum+rem*rem*rem;
			n=n/10;
			System.out.println("sum="+sum);
			if(temp==n)
			{
				System.out.println("Armstrong");
			}
			else
			{
				System.out.println("Not Armstrong");
			}
		}
	}

}
