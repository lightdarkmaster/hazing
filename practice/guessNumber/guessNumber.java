package practice.guessNumber;

import java.util.Scanner;

class guessNumber {
        public static double number = 10;
        public static double guessNumber;
        private static boolean correct;
    public static void main(String[] args) {

        do {
             try (Scanner input = new Scanner(System.in)) {
                System.out.println("Enter Guess Number : ");
                guessNumber = input.nextDouble();
            }
            if (guessNumber > number) {
                System.out.println("Your Guess it too High ");
            } else if (guessNumber < number) {
                System.out.println("Your Guess is too Low ");
            } else {
                System.out.println("You got It! ");
                correct = true;
            }
            System.out.println(correct);

        } while (!correct);
        System.out.println(correct);

    }
}