package Exam;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String: ");
		String og = sc.nextLine();
		
		String rev = "";
		
		for(int i = og.length()-1; i >=0; i--)
		{
			rev = rev + og.charAt(i);
		}
		System.out.println("Original String : "+og);
		System.out.println("Reversed String: "+rev);
	}

}
