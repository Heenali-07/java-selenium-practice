package Exam;

import java.util.LinkedList;
import java.util.Scanner;

public class reverseLinkedList {

	public static void main(String[] args)
	{
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter how many numbers you want in linked list: ");
		int n = sc.nextInt();
		LinkedList <Integer> list =  new LinkedList<>();
		System.out.println("Enter numbers in linked list: ");
		for(int i = 0; i <n; i++ )
		{
			list.add(sc.nextInt());
		}
		System.out.println("Original Lined List: "+list);
		//logic to reverse linked list
		
		LinkedList <Integer> reversedList =  new LinkedList<>();
		for(int j = list.size()-1; j>=0; j--)
		{
			reversedList.add(list.get(j));
		}
		System.out.println("Reversed LinkList: "+reversedList);
	}

}
