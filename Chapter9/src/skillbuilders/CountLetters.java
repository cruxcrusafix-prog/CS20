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


System.out.print("Enter a phrase: ");
phrase = input.nextLine();

phrase = phrase.toUpperCase();

phraseLetters = phrase.toCharArray();

/* counts only valid letters in the phrase */
for (int letter = 0; letter < phraseLetters.length; letter++) {
    if (phraseLetters[letter] >= LOW && phraseLetters[letter] <= HIGH) {
        offset = phraseLetters[letter] - LOW;
        letterCounts[offset] += 1;
    }
}


for (int i = LOW; i <= HIGH; i++) {
    System.out.println((char) i + ": " + letterCounts[i - LOW]);
}
//closes the program
input.close();
}
}

	
	
	