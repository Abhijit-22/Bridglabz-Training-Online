//Solve in java :- Find sum of 3 x 3 matrix digonal sum with its approach

public class Matrix {

    public static void main(String[] args) {

        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int n = 3;

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (i == j) {
                    primarySum += arr[i][j];
                }

                if (i + j == n - 1) {
                    secondarySum += arr[i][j];
                }
            }
        }

        System.out.println("Primary Diagonal Sum: " + primarySum);
        System.out.println("Secondary Diagonal Sum: " + secondarySum);
        System.out.println("Total Diagonal Sum: "
                + (primarySum + secondarySum - arr[1][1]));
    }
}
