package Exam;

public class CheckVowelsPresent {

	public static void main(String[] args)
	{
		String str = "xml";
		str = str.toLowerCase();
		boolean hasVowel = true;
		for(int i =0; i <= str.length()-1; i++ )
		{
			char ch = str.charAt(i);
			if(ch == 'a'|| ch=='e'|| ch=='i'|| ch =='o'|| ch =='u')
			{
				hasVowel = true;
			}
			else
			{
				hasVowel = false;
			}
		}
		if (hasVowel == true)
		{
			System.out.println("String contains Vowels");
		}
		else
		{
			System.out.println("String does not contain vowels");
		}
	

	}

}
