
import java.util.Scanner;

public class NaturalSumFor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();

        if (number > 0) {

            int sum = 0;

            for (int i = 1; i <= number; i++) {
                sum = sum + i;
            }

            int formulaSum = number * (number + 1) / 2;

            System.out.println("Sum using for loop: " + sum);
            System.out.println("Sum using formula: " + formulaSum);

            if (sum == formulaSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are different.");
            }

        } else {
            System.out.println("Please enter a natural number.");
        }
    }
}
