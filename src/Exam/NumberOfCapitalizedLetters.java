package Exam;

public class NumberOfCapitalizedLetters {

	public static void main(String[] args)
	{
		String str= "Hello This Is Java Program";
		int count =0;
		String[] words= str.split(" ");
		
		for(String word : words)
		{
			if (word.length()>0 && Character.isUpperCase(word.charAt(0)))
			{
				count++;
			}
		}
		System.out.println("Count: "+count);
	}

}
