//Problem Statement 2

import java.util.Scanner;

public class FreightCargo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        String hazardous = sc.next();
        String priority = sc.next();

        double rate = 0;
        double baseCharge;
        double heavyFee = 0;
        double hazardFee = 0;
        double total;
        double priorityTotal;

        if (zone == 'N') {
            rate = 12;
        }
        else if (zone == 'S') {
            rate = 15;
        }
        else if (zone == 'E') {
            rate = 18;
        }
        else if (zone == 'W') {
            rate = 14;
        }

        baseCharge = weight * rate;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous.equalsIgnoreCase("Yes")) {
            hazardFee = 500;
        }

        total = baseCharge + heavyFee + hazardFee;

        if (priority.equalsIgnoreCase("Yes")) {
            priorityTotal = total * 1.25;
        }
        else {
            priorityTotal = total;
        }

        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total : Rs %.2f%n", priorityTotal);

        sc.close();
    }
}
