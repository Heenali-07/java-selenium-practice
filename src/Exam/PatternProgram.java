package Exam;

public class PatternProgram {

	public static void main(String[] args)
	{
		for(int i =1; i<=5;i++) //row
		{
			for(int j = 1; j<=i; j++)//column
			{
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println("---------------------------------------------------");
		for(int i = 5; i >=1;i--)
		{
			for (int j=1; j<=i;j++)
			{System.out.print("*");}
			System.out.println();
		}
		System.out.println("---------------------------------------------------");
		for(int i =1; i<=5;i++) //row
		{
			for(int j = 1; j<=i; j++)//column
			{
				System.out.print(j);
			}
			System.out.println();
		}
		System.out.println("---------------------------------------------------");
		for(int i =5; i>=1;i--) //row
		{
			for(int j = 1; j<=i; j++)//column
			{
				System.out.print(j);
			}
			System.out.println();
		}
		
	}

}
