
import java.util.Arrays;

public class ConsecutiveNumber {
    public static void main(String[] args) {

        int arr[] = {100, 4, 200, 1, 3, 2};

        Arrays.sort(arr);

        int currentCount = 1;
        int longestCount = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] == arr[i - 1]) {
                continue;
            }

            else if (arr[i] == arr[i - 1] + 1) {
                currentCount++;
            }

            else {
                currentCount = 1;
            }

            if (currentCount > longestCount) {
                longestCount = currentCount;
            }
        }

        System.out.println("Longest Consecutive Run Length: " + longestCount);
    }
}
