/*
 * Name: Dan D
 * Date: 3/15/2026
 * Assignment SDC230 Week 2 PA - Smallest Number
 */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        //Header
        System.out.println("");
        System.out.println("Dan D - SDC230 Week 2 PA - Smallest Number");

        //Ask the user how many integers they would like to enter. Then, using that number, use a for loop to
        //ask the user to enter that many integers.

        Scanner input = new Scanner(System.in);

        System.out.print("How many integers would you like to enter? ");
        int numCount = input.nextInt();
        int lowestInt = Integer.MAX_VALUE;

        for (int i = 0; i < numCount; i++) {
            System.out.print("Enter an integer: ");
            int userInt = input.nextInt();

            //As the user enters integers, determine if the integer is the smallest one entered so far. 
            //If it is, store it as the smallest integer.
            if (lowestInt >= userInt) {
                lowestInt = userInt;
            }
        }
        System.out.println("The smallest integer entered is: " + lowestInt);
    }
}
