package skillbuilders;

import java.util.Scanner;

	public class CountLetters {
	    
	public static void main(String[] args) {
final int LOW = 'A';   // smallest possible letter value
final int HIGH = 'Z';  // highest possible letter value
int[] letterCounts = new int[HIGH - LOW + 1];

Scanner input = new Scanner(System.in);	
String phrase;
char[] phraseLetters;
int offset;

// Read full phrase from user
System.out.print("Enter a phrase: ");
phrase = input.nextLine();

phrase = phrase.toUpperCase();

phraseLetters = phrase.toCharArray();
}
}
	
	
	