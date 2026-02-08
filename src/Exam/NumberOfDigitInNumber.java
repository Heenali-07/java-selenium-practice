package Exam;

import java.util.Scanner;

public class NumberOfDigitInNumber {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enetr a number: ");
		int num = sc.nextInt();
		int count = 0;
		
		
		while(num!=0)
		{
			int digit = num % 10; 
			
			if (digit >=0)
			{count ++;}
			
			//reverse = reverse * 10 + digit;
			
			num = num/10;
		}
		System.out.println("count is : "+count);
		sc.close();
	}

}
