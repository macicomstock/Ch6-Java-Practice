/*This while loop takes integer values as input from the user and finds
the sum of those integers until the user types in the value -1 (which is
not added).

The program then prints the sum*/

import java.util.Scanner;

public class CH06PE23 {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    System.out.print( "Enter an integer value, enter -1 to stop >");
    int value = scan.nextInt( );
    //Your code goes here
    int sum = 0;
    while (value != -1){
        sum += value;
        System.out.print("Enter an integer value, enter -1 to stop > ");
        value = scan.nextInt();
    }

    System.out.println("The sum is " + sum + ".");
    scan.close();
    }
}