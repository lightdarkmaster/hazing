package practice.guessNumber;
import java.util.Scanner;
public class calculator {

    public static double num1, num2;
    public static void main(String[] args){

        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter The First Number : ");
            num1 = input.nextDouble();
            System.out.println("Enter The Second Number : ");
            num2 = input.nextDouble();
        }
        add(num1, num2);
        subtract(num1, num2);
        multiply(num1, num2);
        divide(num1, num2);

        System.out.println("---------------------------------------------------");
        
    }

    public static void add(double num1, double num2){
        double result = num1 + num2;
        System.out.println("The Sum is : " + result);
    }


    public static void subtract(double num1, double num2){
        double diffrerence = num1 - num2;
        System.out.println("The Diffrerence is : " + diffrerence);
    }

    public static void multiply(double num1, double num2){
        double product = num1 * num2;
        System.out.println("The Product is : " + product);
    }

    public static void divide(double num1, double num2){
        double quotient = num1 / num2;
        System.out.println("The Quotient is : " + quotient);
    }
    public static void computeAverage(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        double average = (double) sum / numbers.length;
        System.out.println("Average: " + String.format("%.3f", average));

    }
}
