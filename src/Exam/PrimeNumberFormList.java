package Exam;

public class PrimeNumberFormList {

	public static void main(String[] args) 
	{

		int[] arr = {3,5,7,11,13};
		for(int num : arr)
		{
			if (isPrime(num))
			{
				System.out.println(num+ " is Prime number");
			}
			else
			{
				System.out.println(num+ " is not prime");
			}
			
		}

	}
	public static boolean isPrime(int n)
	{
		if(n <=1)
		{
			return false;
		}
		for(int i = 2; i <=Math.sqrt(n); i++)
		{
		if(n%i ==0)
			return false;
			break;
		}
		return true;
	}

}
