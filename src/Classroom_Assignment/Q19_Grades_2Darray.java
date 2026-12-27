package Classroom_Assignment;
import java.util.Scanner;
public class Q19_Grades_2Darray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        double[][] marks = new double[n][3];
        double[] percentage = new double[n];
        char[] grade = new char[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Details of student " + (i + 1));
            System.out.print("Enter marks of Physics of student "+(i+1)+" : ");
            marks[i][0] = sc.nextDouble();
            System.out.print("Enter marks of Chemistry of student "+(i+1)+" : ");
            marks[i][1] = sc.nextDouble();
            System.out.print("Enter marks of maths of student "+(i+1)+" : ");
            marks[i][2] = sc.nextDouble();
            if (marks[i][0] < 0 || marks[i][1] < 0 || marks[i][2] < 0 ||
                    marks[i][0] > 100 || marks[i][1] > 100 || marks[i][2] > 100) {
                System.out.println("invalid marks");
                i--;
                continue;
            }
        }
        for (int i = 0; i < n; i++) {
            percentage[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3;
            if (percentage[i] >= 80) {
                grade[i] = 'A';
            } else if (percentage[i] >= 70) {
                grade[i] = 'B';
            } else if (percentage[i] >= 60) {
                grade[i] = 'C';
            } else if (percentage[i] >= 50) {
                grade[i] = 'D';
            } else if (percentage[i] >= 40) {
                grade[i] = 'E';
            } else {
                grade[i] = 'R';
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1));
            System.out.println("Marks of Physics of Student "+(i+1)+ " are: " + marks[i][0]);
            System.out.println("Marks of Chemistry of Student "+(i+1)+ " are: " + marks[i][1]);
            System.out.println("Marks of Maths of Student "+(i+1)+ " are: " + marks[i][2]);
            System.out.println("percentage of Student "+(i+1)+ percentage[i]);
            System.out.println("Grade of student " + (i+1)+grade[i]);
        }
        sc.close();
    }
}
