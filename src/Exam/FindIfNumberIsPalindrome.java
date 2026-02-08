package Exam;

import java.util.Scanner;

public class FindIfNumberIsPalindrome {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number to check if it is a palindrome: ");
		int num = sc.nextInt();
		int orignal = num;
		int reverse = 0;
		
		while(num!=0)
		{
			int digit = num % 10; 
			
			reverse = reverse * 10 + digit;
			
			num = num/10;
		}
		if(reverse == orignal)
		System.out.println("number is palindrome");
		else
		System.out.println("Not a palindrome");
sc.close();
	}

}
