
import java.util.Scanner;

public class NaturalSumWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();

        if (number > 0) {

            int sum = 0;
            int i = 1;

            while (i <= number) {
                sum = sum + i;
                i++;
            }

            int formulaSum = number * (number + 1) / 2;

            System.out.println("Sum using while loop: " + sum);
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
