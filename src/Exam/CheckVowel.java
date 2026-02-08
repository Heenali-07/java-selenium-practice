package Exam;

public class CheckVowel {

	public static void main(String[] args) 
	{
		String str ="Hello This is my Java Program";
		
		str= str.toLowerCase();
		
		boolean hasVowel = false;
		
		for(int i = 0; i < str.length(); i++)
		{
			char ch = str.charAt(i);
			if (ch == 'a' || ch == 'e' || ch =='i' || ch == 'o' || ch =='u')
			{
				hasVowel = true;
				break;
			}
		}
		if (hasVowel)
		{
			System.out.println("String  contain  vowels");
		}
		else 
		{
			System.out.println("String does not contains vowel");
		}

	}

}
