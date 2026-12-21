public class Q3_student_marks {
    public static void main(String[] args) {

        int[][] marks = {
                {80, 70, 90},
                {60, 80, 70},
                {100, 90, 80}
        };
        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 3; j++) {
                sum = sum + marks[i][j];
            }
            double average = sum / 3.0;
            System.out.printf("Student %d Avg: %.2f",
                    i + 1, average);
            if (i < 2) {
                System.out.print(" | ");
            }
        }

        System.out.println();
        for (int j = 0; j < 3; j++) {
            int sum = 0;
            for (int i = 0; i < 3; i++) {
                sum = sum + marks[i][j];
            }
            double average = sum / 3.0;
            System.out.printf("Subject %d Avg: %.2f",
                    j + 1, average);
            if (j < 2) {
                System.out.print(" | ");
            }
        }
    }
}
