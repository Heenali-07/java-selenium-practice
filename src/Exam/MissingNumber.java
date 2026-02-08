package Exam;

public class MissingNumber {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int [] arr = {1,2,4,5};
		int n = 5;//highest number
		int sum=0;
		for(int num : arr)
		{
			sum = sum+ num; // find sum of numbers in array
		}
		// find sum of actual array
		
		int totalsum = n *(n+1)/2;
		
		int missing = totalsum-sum;
		System.out.println("missing number:"+missing);
				
	}

}
