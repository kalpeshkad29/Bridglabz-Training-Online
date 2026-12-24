public class SaddlePoint {
    public static void main(String[] args) {
        int[][] arr = {
                {3, 7, 8},
                {9, 11, 13},
                {15, 16, 17}
        };
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            int min = arr[i][0];
            int col = 0;
            for (int j = 1; j < arr[i].length; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }
            boolean isSaddle = true;
            for (int j = 0; j < arr[i].length; j++) {
                if (j != col && arr[i][j] == min) {
                    isSaddle = false;
                    break;
                }
            }
            for (int k = 0; k < arr.length; k++) {
                if (arr[k][col] > min) {
                    isSaddle = false;
                    break;
                }
            }
            if (isSaddle == true) {
                System.out.println("Saddle Point: " + min
                        + " at (Row " + (i + 1)
                        + ", Col " + (col + 1) + ")");
                found = true;
            }
        }
        if (found == false) {
            System.out.println("No Saddle Point Found");
        }
    }
}