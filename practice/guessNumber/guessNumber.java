package practice.guessNumber;

import java.util.Scanner;

class guessNumber {

 public static void main(String[] args) {

        double number = 10;
        double guessNumber = 0;

        Scanner input = new Scanner(System.in);

        do {
            System.out.print("Enter Guess Number: ");
            guessNumber = input.nextDouble();

            if (guessNumber > number) {
                System.out.println("Your guess is too High!");

            } else if (guessNumber < number) {
                System.out.println("Your guess is too Low!");

            } else {
                System.out.println("You got It!");
            }

            System.out.println("Your Guess is: " + guessNumber);
            System.out.println();

        } while (number != guessNumber);

        System.out.println("Your Guess is Correct!");

        input.close();
    }
}