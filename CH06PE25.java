/*This loop takes words as input from the user and concatenates them
until the user types in the word "end" (which is not concatenated).
The code then outputs the concatenated String.*/

import java.util.Scanner;

public class CH06PE25 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
    String sentence = "";
    String word;
    // your code goes here
    System.out.println("Enter a word (Type 'end' to stop) > ");
    word = scan.next();

    while (!word.equals( "end" ) )
    {
    // and your code goes here
    sentence += word + " ";
    System.out.println("Enter a word (Type 'end' to stop) > ");
    word = scan.next();
    }
    System.out.println( "The sentence is "+sentence);
    }
}