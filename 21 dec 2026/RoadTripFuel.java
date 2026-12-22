//Problem Statement 7

import java.util.Scanner;

public class RoadTripFuel {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ROAD TRIP FUEL CALCULATOR =====");

        System.out.print("Enter total trip distance (in km): ");
        double distance = sc.nextDouble();

        System.out.print("Enter car mileage (km per liter): ");
        double mileage = sc.nextDouble();

        System.out.print("Enter petrol price (Rs per liter): ");
        double petrolPrice = sc.nextDouble();

        System.out.print("Enter number of friends: ");
        int friends = sc.nextInt();

        if (distance < 0 || mileage <= 0 ||
                petrolPrice < 0 || friends <= 0) {

            System.out.println("Invalid input! Please enter valid values.");

        } else {

            double fuelNeeded = distance / mileage;

            double totalCost = fuelNeeded * petrolPrice;

            double share = totalCost / friends;

            System.out.println("\n===== ROAD TRIP SUMMARY =====");

            System.out.printf("Fuel Needed       : %.2f L%n", fuelNeeded);

            System.out.printf("Total Fuel Cost   : Rs %.2f%n", totalCost);

            System.out.printf("Share Per Head    : Rs %.2f%n", share);
        }

        sc.close();
    }
}
