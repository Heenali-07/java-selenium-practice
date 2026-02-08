package Exam;

import java.util.ArrayList;
import java.util.Scanner;

public class OnlyOddNumbersInArrayList {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter now many number you wnat in a list");
		int n = sc.nextInt();
		
		ArrayList <Integer> numbers = new ArrayList <>();
		// to enter numbers in array  at runtime 
		System.out.println("Enter numbers in an array list:");
		for(int i =0; i < n; i ++)
		{
			numbers.add(sc.nextInt());
		}
		//logic for odd number checking 
		boolean isOdd = true;
		// loop using for each loop. 
		for(int number : numbers)
		{
			if (number % 2 == 0)
			{
				isOdd = false;
				break;
			}
		}
		if (isOdd)
		{
			System.out.println("List contain all odd numbers");
		}
		else 
		{
			System.out.println("List does not contain all odd numbers");
		}
	}

}
