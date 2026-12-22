//Problem Statement 5

import java.util.Scanner;

public class LoanApproval
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Credit Score (0-900): ");
        int creditScore = sc.nextInt();

        System.out.print("Enter Annual Income (in Rs): ");
        double income = sc.nextDouble();

        System.out.print("Enter Debt-to-Income Ratio (%): ");
        double debtRatio = sc.nextDouble();

        System.out.println("\n===== LOAN APPLICATION RESULT =====");

        if (creditScore < 600) {

            System.out.println("Loan Decision: Rejected");

        }
        else if (creditScore >= 750 && debtRatio <= 40) {

            System.out.println("Loan Decision: Approved (Prime 9.0%)");

        }
        else if (creditScore >= 600 && creditScore <= 749
                && debtRatio <= 35 && income >= 400000) {

            System.out.println("Loan Decision: Approved (Standard 11.5%)");

        }
        else {

            System.out.println("Loan Decision: Manual Review");

        }

        sc.close();
    }
}
