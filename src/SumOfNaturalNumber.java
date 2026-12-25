import java.util.Scanner;
public class SumOfNaturalNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if (number > 0) {
            int formulaSum =  number * (number + 1) / 2;
            int loopSum = 0;
            int i = 1;

            while (i <= number) {
                loopSum = loopSum + i;
                i++;
            }
            System.out.println("Sum using formula = " + formulaSum);
            System.out.println("Sum using while loop = " + loopSum);
            if (formulaSum == loopSum) {
                System.out.println("Both results are correct");
            } else {
                System.out.println("Both results are different");
            }
        }
        else {
            System.out.println("The number is not a natural number");
        }
        sc.close();
    }
}
