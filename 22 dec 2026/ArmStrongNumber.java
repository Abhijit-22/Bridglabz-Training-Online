//
//public class ArmStrongNumber {
//
//    public static void main(String[] args) {
//
//        int[] numbers = {153, 240, 370};
//
//        for (int num : numbers) {
//
//            int original = num;
//            int sum = 0;
//
//            while (num > 0) {
//
//                int digit = num % 10;
//
//                sum = sum + (digit * digit * digit);
//
//                num = num / 10;
//            }
//
//            if (sum == original) {
//                System.out.println(original + " -> Special Match");
//            } else {
//                System.out.println(original + " -> Regular");
//            }
//        }
//    }
//}


import java.util.Scanner;

public class ArmStrongNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int temp = num;
        int count = 0;
        int sum = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        while (num > 0) {

            int digit = num % 10;

            sum = sum + (int)Math.pow(digit, count);

            num = num / 10;
        }

        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}

