/*This while loop takes an integer input from the user, 
then prompts for additional integers and prints
all integers that are greater than or equal to the original input 
until the user enters 20, which is not printed*/

import java.util.Scanner;

public class CH06PE22 {
    public static void main(String[] args) {
    System.out.print( "Enter starting integer > ");
    Scanner scan = new Scanner(System.in);
    int start = scan.nextInt( );
    // your code goes herE
    int num = 0;
    while (true) {
        System.out.println("Enter integer >");
        num=scan.nextInt();
        if (num == 20) {
            break;
        }
        if (num >= start) {
            System.out.println(num);
        }
    }

    scan.close();
    }
}