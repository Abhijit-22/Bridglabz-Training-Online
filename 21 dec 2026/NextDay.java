//Problem Statement 3

import java.util.Scanner;

public class NextDay {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        boolean leapYear = false;

        if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {
            leapYear = true;
        }

        int[] days = {
                31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31
        };

        if (leapYear) {
            days[1] = 29;
        }

        if (day < days[month - 1]) {

            day++;

        } else {

            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf(
                "Next Date: %02d-%02d-%04d",
                day, month, year
        );

        sc.close();
    }
}
