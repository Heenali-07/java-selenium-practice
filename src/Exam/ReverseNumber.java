package Exam;

public class ReverseNumber {

	public static void main(String[] args) 
	{
		int n= 123;
		int result = 0;
		
		
		while (n!=0)
		{
			int digit = n % 10; // to get the last digit  - 3- 2
			
			result = result * 10 + digit; // 0*10+3 =3, 
			
			n = n / 10; // to remove last digit -12
		}
		
		System.out.println("reverse number"+result);
		
	}

}
