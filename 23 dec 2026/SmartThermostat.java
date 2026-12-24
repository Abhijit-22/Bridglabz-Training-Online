
import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S = Summer, W = Winter): ");
        String season = sc.next();

        System.out.print("Enter Room Temperature: ");
        double temp = sc.nextDouble();

        String mode;
        String seasonName;

        if (season.equalsIgnoreCase("S")) {

            seasonName = "Summer";

            if (temp > 28) {
                mode = "High Cool";
            }
            else if (temp >= 23) {
                mode = "Eco Cool";
            }
            else {
                mode = "Fan Only";
            }

        }

        else if (season.equalsIgnoreCase("W")) {

            seasonName = "Winter";

            if (temp < 16) {
                mode = "High Heat";
            }
            else if (temp <= 22) {
                mode = "Eco Heat";
            }
            else {
                mode = "Fan Only";
            }

        }

        else {
            System.out.println("Invalid Season!");
            sc.close();
            return;
        }

        System.out.println("\n----- THERMOSTAT RESULT -----");

        System.out.printf("Season: %s | Temp: %.1f C -> Mode: %s%n",
                seasonName, temp, mode);

        sc.close();
    }
}
