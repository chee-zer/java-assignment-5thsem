// 2.6
import java.util.Scanner;

public class SumDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number between 0 and 1000: ");
        int number = input.nextInt();

        int sum = 0;
        int remaining = number;

        sum += remaining % 10;
        remaining /= 10;

        sum += remaining % 10;
        remaining /= 10;

        sum += remaining % 10;

        System.out.println("The sum of the digits is " + sum);
    }
}