//4. Roll Number Batch Frequency Tally Board
//Scenario:
//At SportsMeet check-in, coach Vikram collects team jersey tags ([3, 1, 3, 2, 1, 3, 4]) and counts exactly how many players wear each jersey number in arrival order without repeating any line.
//Skip any jersey number already printed earlier and count all occurrences of each distinct jersey number.
//        1. Avoid Duplicates: Track already-counted jersey positions so each unique number prints once.
//2. Tally Format: Print '<tag> -> <count> player(s)'.
//Problem Requirement
//Count occurrences of each distinct number in a list while printing each number only once.
//        Sample Input
//Jersey Tags: [3, 1, 3, 2, 1, 3, 4]
//Sample Output
//3 -> 3 player(s)
//1 -> 2 player(s)
//2 -> 1 player(s)
//4 -> 1 player(s)

//Approach : Brute Force Approach using Nested Loops and a Visited Array

public class JerseyFrequency {

    public static void main(String[] args) {

        int[] jersey = {3, 1, 3, 2, 1, 3, 4};
        int n = jersey.length;

        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {

            if (visited[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < n; j++) {

                if (jersey[i] == jersey[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(jersey[i] + " -> "
                    + count + " player(s)");
        }
    }
}
