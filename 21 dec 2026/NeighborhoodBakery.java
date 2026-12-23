//Problem Statement 6

import java.util.Scanner;

public class NeighborhoodBakery {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double breadPrice = 40.00;
        double bunPrice = 15.00;
        double bagFee = 5.00;

        System.out.println("===== WARMCRUST BAKERY =====");

        System.out.print("Enter number of Bread Loaves: ");
        int loaves = sc.nextInt();

        System.out.print("Enter number of Butter Buns: ");
        int buns = sc.nextInt();

        double breadTotal = loaves * breadPrice;

        double bunTotal = buns * bunPrice;

        double total = breadTotal + bunTotal + bagFee;

        System.out.println("\n===== CUSTOMER RECEIPT =====");

        System.out.printf(
                "Bread Loaves (%d x Rs 40.00): Rs %.2f%n",
                loaves, breadTotal
        );

        System.out.printf(
                "Butter Buns (%d x Rs 15.00): Rs %.2f%n",
                buns, bunTotal
        );

        System.out.printf(
                "Carry Bag Fee             : Rs %.2f%n",
                bagFee
        );

        System.out.println("-----------------------------");

        System.out.printf(
                "Total Payable              : Rs %.2f%n",
                total
        );

        System.out.println("=============================");

        sc.close();
    }
}
