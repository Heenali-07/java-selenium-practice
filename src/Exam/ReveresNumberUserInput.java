package Exam;

import java.util.Scanner;

public class ReveresNumberUserInput {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enetr a number to reverse: ");
		int n = sc.nextInt();
		
		int reverse = 0;
		
		// %: will give reminder 123%10 = 3
		// / : will give quotient 123/10= 12
		
		while (n!=0)
		{
			int digit = n % 10; // to get the last digit 
			reverse = reverse * 10 + digit; // 3
			n = n / 10; // to remove last digit 
		}
		System.out.println("After reverse the number is: "+reverse);
sc.close();
	}

}
