
public class PrimeNumber {

    public static void main(String[] args) {

        int start = 10;
        int end = 30;

        int count = 0;

        System.out.print("Primes (" + start + "-" + end + "): [");

        boolean first = true;

        for (int i = start; i <= end; i++) {

            boolean isPrime = true;

            for (int j = 2; j < i; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {

                if (!first) {
                    System.out.print(", ");
                }

                System.out.print(i);

                first = false;
                count++;
            }
        }

        System.out.println("] | Count: " + count);
    }
}
