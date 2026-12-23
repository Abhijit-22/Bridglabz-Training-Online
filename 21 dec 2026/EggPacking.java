//Problem Statement 8

import java.util.Scanner;

public class EggPacking {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SUNRISE POULTRY FARM =====");

        System.out.print("Enter total eggs collected: ");
        int totalEggs = sc.nextInt();

        if (totalEggs < 0) {

            System.out.println("Invalid input! Egg count cannot be negative.");

        } else {

            int fullTrays = totalEggs / 12;

            int leftoverEggs = totalEggs % 12;

            System.out.println("\n===== DAILY EGG PACKING REPORT =====");

            System.out.println("Total Eggs      : " + totalEggs);

            System.out.println("Full Trays (12) : " + fullTrays);

            System.out.println("Leftover Eggs   : " + leftoverEggs);
        }

        sc.close();
    }
}
