
import java.util.Scanner;
import java.util.ArrayList;

public class PrimeNumberFactorization {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        ArrayList<Integer> factors = new ArrayList<>();

        for (int i = 2; i <= n / i; i++) {

            while (n % i == 0) {

                factors.add(i);

                n = n / i;
            }
        }

        if (n > 1) {
            factors.add(n);
        }

        System.out.println("Prime Factors: " + factors);

        sc.close();
    }
}
