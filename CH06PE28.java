/*This loop reads integers from the user until the user enters either
or 100. Then it prints the sum of the numbers entered (excluding the
0 or 100).*/

import java.util.Scanner;

public class CH06PE28 {
    public static void main(String[] args) {
    // Your code goes here
    Scanner scan = new Scanner(System.in);
    int sum = 0;
    int num;
    System.out.println("Enter an integer (0 or 100 to stop) > ");
    num = scan.nextInt();

    while (num != 0 && num != 100) {
        sum += num;
        System.out.println("Enter an integer (0 or 100 to stop) > ");
        num = scan.nextInt();
    }
    System.out.println("The sum is " + sum + ".");
    scan.close();

    }
}