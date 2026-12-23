import java.util.Scanner;

public class two_way_square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter matrix size: ");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int primarySum = 0;
        int secondarySum = 0;
        for (int i = 0; i < n; i++) {
            primarySum = primarySum + arr[i][i];
            secondarySum = secondarySum + arr[i][n - 1 - i];
        }
        System.out.println("Primary Diagonal: " + primarySum);
        System.out.println("Secondary Diagonal: " + secondarySum);
        sc.close();
    }
}
