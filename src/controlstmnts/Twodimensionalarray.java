package controlstmnts;

import java.util.Scanner;

public class Twodimensionalarray 

{

	public static void main(String[] args)
	{
		int[][] ar=new int[3][2];
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<2;j++)
			{
				ar[i][j]=sc.nextInt();
				
			}
		}
		System.out.println("entered number=");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<2;j++)
			{
				System.out.print(ar[i][j]+" ");
			}
			System.out.println();
	}

	}
}
