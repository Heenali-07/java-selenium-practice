package Exam;

import java.util.HashSet;

public class RemoveDuplicates {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int[] arr = {2,5,2,7,8,5,9,4};
		HashSet <Integer> set = new HashSet<>();
		for(int num : arr)
		{
			set.add(num);
		}
		System.out.println("array contains:"+set); } 

}
