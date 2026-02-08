package Exam;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) 
	{	
		// cube/ square of digits sum  is equal to that number
		 
		System.out.println("Enter number to check if number is armstrong number: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int original = n;
		int sum = 0 ;
		
		while (n!=0)
		{
			int digit = n % 10; // give last digit 
			sum = sum + (digit * digit * digit);
			n = n / 10 ;
		}
		 if (sum == original)
	            System.out.println(original + " is an Armstrong number.");
	        else
	            System.out.println(original + " is NOT an Armstrong number.");
sc.close();
	}

}
