//3. Student Subject Marks 3x3 Group-Average Grid
//Scenario:
//Teacher Kavita keeps marks for 3 students across 3 subjects (Math, Science, English) inside a 3-by-3 table. Before the parent meeting, she prints every student's individual average as well as the group average for each subject column.
//Sum across rows for student averages and down columns for subject averages.
//        1. Row Averages: Compute average marks per student.
//2. Column Averages: Compute average marks per subject.
//        Problem Requirement
//Compute both per-row student averages and per-column subject averages across a 3-by-3 table.
//        Sample Input
//S1:[80,70,90] | S2:[60,80,70] | S3:[100,90,80]
//Sample Output
//Student 1 Avg: 80.00 | Student 2 Avg: 70.00 | Student 3 Avg: 90.00
//Subject 1 Avg: 80.00 | Subject 2 Avg: 80.00 | Subject 3 Avg: 80.00

//_________________________________________________________________________________________

//Approach : Using Nested Loops

public class StudentAverage {

    public static void main(String[] args) {

        int[][] marks = {
                {80, 70, 90},
                {60, 80, 70},
                {100, 90, 80}
        };

        for (int i = 0; i < 3; i++) {

            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum += marks[i][j];
            }

            double average = (double) sum / 3;

            System.out.printf("Student %d Avg: %.2f%n",
                    i + 1, average);
        }

        for (int j = 0; j < 3; j++) {

            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum += marks[i][j];
            }

            double average = (double) sum / 3;

            System.out.printf("Subject %d Avg: %.2f%n",
                    j + 1, average);
        }
    }
}
