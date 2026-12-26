import java.util.Scanner;
public class greatest_factor_using_while_loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();
        int greatestFactor = 1;
        if (number > 1) {
            int i =number-1;
            while ( i >= 1) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
                i--;
            }
            System.out.println("Greatest factor = " + greatestFactor);
        } else {
            System.out.println("Enter a number greater than 1");
        }
        sc.close();
    }
}
