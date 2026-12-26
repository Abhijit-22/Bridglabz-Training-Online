
public class MagicSquare {
    public static void main(String[] args) {

        int[][] grid = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };

        int target = 0;

        for (int j = 0; j < 3; j++) {
            target = target + grid[0][j];
        }

        for (int i = 0; i < 3; i++) {

            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum = sum + grid[i][j];
            }

            if (sum != target) {
                System.out.println("Not Magic");
                return;
            }
        }

        for (int j = 0; j < 3; j++) {

            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum = sum + grid[i][j];
            }

            if (sum != target) {
                System.out.println("Not Magic");
                return;
            }
        }

        int leftDiagonal = 0;

        for (int i = 0; i < 3; i++) {
            leftDiagonal = leftDiagonal + grid[i][i];
        }

        if (leftDiagonal != target) {
            System.out.println("Not Magic");
            return;
        }

        int rightDiagonal = 0;

        for (int i = 0; i < 3; i++) {
            rightDiagonal = rightDiagonal + grid[i][2 - i];
        }

        if (rightDiagonal != target) {
            System.out.println("Not Magic");
            return;
        }

        System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
    }
}
