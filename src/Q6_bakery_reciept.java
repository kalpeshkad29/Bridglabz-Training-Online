import java.util.Scanner;

public class Q6_bakery_reciept {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bread loaves: ");
        int loaves = sc.nextInt();

        System.out.print("Enter number of butter buns: ");
        int buns = sc.nextInt();
        final double LOAF_PRICE = 40.00;
        final double BUN_PRICE = 15.00;
        final double BAG_FEE = 5.00;
        double loafTotal = loaves * LOAF_PRICE;
        double bunTotal = buns * BUN_PRICE;


        double total = loafTotal + bunTotal + BAG_FEE;


        System.out.printf("Bread Loaves (%d x Rs %.2f): Rs %.2f%n",
                loaves, LOAF_PRICE, loafTotal);

        System.out.printf("Butter Buns (%d x Rs %.2f): Rs %.2f%n",
                buns, BUN_PRICE, bunTotal);

        System.out.printf("Carry Bag Fee : Rs %.2f%n", BAG_FEE);
        System.out.printf("Total Payable : Rs %.2f%n", total);

        sc.close();
    }
}
