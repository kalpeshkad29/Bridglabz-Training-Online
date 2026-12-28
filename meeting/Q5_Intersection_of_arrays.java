import java.util.ArrayList;
public class Q5_Intersection_of_arrays {
    public static void main(String[] args) {
        int[] A = {10, 20, 20, 30, 50};
        int[] B = {20, 30, 30, 40, 50};
        ArrayList<Integer> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < A.length && j < B.length) {
            if (A[i] < B[j]) {
                i++;
            }
            else if (A[i] > B[j]) {
                j++;
            }
            else {
                if (!result.contains(A[i])) {
                    result.add(A[i]);
                }
                i++;
                j++;
            }
        }
        System.out.println("Unique Shared Codes: " + result);
    }
}