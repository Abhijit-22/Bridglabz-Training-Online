
import java.util.Scanner;

public class UniversityScore {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of Subject 1: ");
        double m1 = sc.nextDouble();

        System.out.print("Enter marks of Subject 2: ");
        double m2 = sc.nextDouble();

        System.out.print("Enter marks of Subject 3: ");
        double m3 = sc.nextDouble();

        if (m1 < 0 || m1 > 100 ||
                m2 < 0 || m2 > 100 ||
                m3 < 0 || m3 > 100) {

            System.out.println("Invalid Marks! Enter marks between 0 and 100.");
            sc.close();
            return;
        }

        double percentage = (m1 + m2 + m3) / 3;

        double score = percentage / 10;

        String standing;

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 &&
                m1 >= 50 && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.printf("\nPercentage: %.2f%%", percentage);
        System.out.printf("\nScore: %.2f/10", score);
        System.out.println("\nStanding: " + standing);

        sc.close();
    }
}
