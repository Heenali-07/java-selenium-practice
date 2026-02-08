package Exam;

public class IsStringPalindrome {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String str ="hello";
		String og=str;
		String rev="";
		for(int i = str.length()-1; i >= 0;i--)
		{
			rev= rev+str.charAt(i);
		}
		System.out.println("after reverseString is: "+rev);
		if(str.equals(rev))
		{
			System.out.println("String is palindrome");
		}
		else {
			System.out.println("Not palindrome");
		}
	}

}
