//Check whether a String is palindrome or not.
package com.programs;

import java.util.Scanner;

public class StringPalindrome {

	private static boolean checkStringForPalindrome(String str){
		boolean isPalindrome = true;
		int left = 0;
		int right = str.length() -1;
		
		while(left<right) {
			if(str.charAt(left) != str.charAt(right)) {
				isPalindrome = false;
				break;
			}
			left++;
			right--;
		}
		
		return isPalindrome;
	}
	
	
	
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {

			System.out.println("Enter the word : ");
			String input = sc.next();
			boolean isPalindrome = checkStringForPalindrome(input);
			if (isPalindrome) {
				System.out.println(input + " is a Palidrome String");
			} else {
				System.out.println(input + " is not a Palidrome String");
			}
		} catch (Exception e) {
			System.out.printf("Error while executing : " + e.getMessage());
		}
	}

}
