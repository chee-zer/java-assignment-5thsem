// 2.7
import java.util.Scanner;

public class YearAndDays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of minutes: ");
        long minutes = input.nextLong();

        long totalDays = minutes / (24 * 60);
        long years = totalDays / 365;
        long remainingDays = totalDays % 365;

        System.out.println(minutes + " minutes is approximately " + years + " years and " + remainingDays + " days");
    }
}