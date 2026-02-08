package Exam;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		// 0 1 1 2 3 5 8 13 21 etc 
		System.out.println("Enter number to create fibonacci series: ");
		int num = sc.nextInt();
		int a = 0;
		int b = 1;
		
		System.out.print("Fibonaci serier is: " +a+ " " +b );
		for(int i = 2; i <=num; i ++)
		{
			int next = a + b;
			System.out.print(" "+next);
			a = b; 
			b = next;
			
		}
		
		sc.close();

	}

}
