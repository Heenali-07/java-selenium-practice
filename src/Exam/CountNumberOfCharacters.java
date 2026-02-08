package Exam;

public class CountNumberOfCharacters {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String str = "Hello World";
		
		//int count = str.length();
		
		//System.out.println("Number of character in string " +str+" : " +count);
		
		int count = 0;
		for(char c : str.toCharArray())
		{
			count++;
		}
		System.out.println("Number of character in string " +str+" : " +count);

	}

}
