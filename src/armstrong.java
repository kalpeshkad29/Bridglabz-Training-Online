public class armstrong {
    public static void main(String[] args) {

        int[] numbers = {153, 240, 370};
        for (int number : numbers) {
            int original = number;
            int sum = 0;
            while (number > 0) {
                int digit = number % 10;
                sum = sum + digit * digit * digit;
                number = number / 10;
            }
            if (sum == original) {
                System.out.println(original + " - Special Match");
            } else {
                System.out.println(original + " - Regular");
            }
        }
    }
}
