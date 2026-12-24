
import java.util.Scanner;

public class HotelRoom {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S = Standard, D = Deluxe, U = Suite): ");
        String room = sc.next();

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Is it Peak Season? (Yes/No): ");
        String peak = sc.next();

        System.out.print("Is it Weekend? (Yes/No): ");
        String weekend = sc.next();

        System.out.print("Do you want Breakfast? (Yes/No): ");
        String breakfast = sc.next();

        double basePrice = 0;

        if (room.equalsIgnoreCase("S")) {
            basePrice = 2500;
        }
        else if (room.equalsIgnoreCase("D")) {
            basePrice = 4000;
        }
        else if (room.equalsIgnoreCase("U")) {
            basePrice = 7000;
        }
        else {
            System.out.println("Invalid Room Type!");
            sc.close();
            return;
        }

        if (nights <= 0) {
            System.out.println("Invalid Number of Nights!");
            sc.close();
            return;
        }

        if (peak.equalsIgnoreCase("Yes")) {
            basePrice = basePrice + (basePrice * 25 / 100);
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            basePrice = basePrice + 500;
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            basePrice = basePrice + 350;
        }

        double total = basePrice * nights;

        System.out.println("\n---------- HOTEL BILL ----------");

        System.out.printf("Room Type: %s%n", room);
        System.out.printf("Number of Nights: %d%n", nights);
        System.out.printf("Nightly Rate: Rs %.2f%n", basePrice);
        System.out.printf("Total Bill: Rs %.2f%n", total);

        System.out.println("--------------------------------");

        sc.close();
    }
}
