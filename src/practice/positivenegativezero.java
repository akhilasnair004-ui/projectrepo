package practice;

import java.util.Scanner;

public class positivenegativezero
{

	public static void main(String[] args)
	{
		//12.positive,negative,zero
		Scanner sc = new Scanner(System.in);

        int num;
        int positive = 0, negative = 0, zero = 0;
        char choice;

        do 
        {
            System.out.print("Enter a number: ");
            num = sc.nextInt();

            if (num > 0) {
                positive++;
            } else if (num < 0) {
                negative++;
            } else {
                zero++;
            }

            System.out.print("Do you want to continue? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("Positive numbers: " + positive);
        System.out.println("Negative numbers: " + negative);
        System.out.println("Zeros: " + zero);
    }

	}



