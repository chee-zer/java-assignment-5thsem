// 2.13
import java.util.Scanner;

public class CompoundValue {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the monthly saving amount: ");
        double savings = input.nextDouble();

        double monthlyRate = 0.05 / 12;
        double value = 0;

        value = (savings + value) * (1 + monthlyRate);
        value = (savings + value) * (1 + monthlyRate);
        value = (savings + value) * (1 + monthlyRate);
        value = (savings + value) * (1 + monthlyRate);
        value = (savings + value) * (1 + monthlyRate);
        value = (savings + value) * (1 + monthlyRate);

        System.out.printf("After the sixth month, the account value is $%.2f%n", value);
    }
}