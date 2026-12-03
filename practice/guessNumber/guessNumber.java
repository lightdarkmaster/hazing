package practice.guessNumber;

import java.util.Scanner;

class guessNumber {

 public static void main(String[] args) {

        double number = 10;
        double guessNumber = 0;

        try (Scanner input = new Scanner(System.in)) {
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
        }
    }

    public static void computeAverage(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        double average = (double) sum / numbers.length;
        System.out.println("Average: " + String.format("%.3f", average));

    }

    public static void bubbleSort(int[] numbers) {
        int n = numbers.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    // Swap numbers[j] and numbers[j+1]
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
    }

}