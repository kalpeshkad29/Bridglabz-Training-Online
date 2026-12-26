public class MagicSquare {
    public static void main(String[] args) {
        int[][] matrix = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };
        int target = matrix[0][0] + matrix[0][1] + matrix[0][2];
        for (int i = 0; i < 3; i++) {
            int rowSum = matrix[i][0] + matrix[i][1] + matrix[i][2];
            if (rowSum != target) {
                System.out.println("Not Magic");
                return;
            }
        }
        for (int i = 0; i < 3; i++) {
            int colSum = matrix[0][i] + matrix[1][i] + matrix[2][i];
            if (colSum != target) {
                System.out.println("Not Magic");
                return;
            }
        }
        int diagonal1 = matrix[0][0] + matrix[1][1] + matrix[2][2];
        int diagonal2 = matrix[0][2] + matrix[1][1] + matrix[2][0];
        if (diagonal1 != target || diagonal2 != target) {
            System.out.println("Not Magic");
            return;
        }
        System.out.println("Magic Square Check: Valid (Target Sum: "
                + target + ")");
    }
}
