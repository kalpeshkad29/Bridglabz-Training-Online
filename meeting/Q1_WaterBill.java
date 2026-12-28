import java.util.Scanner;
public class Q1_WaterBill {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter usage of water in L: ");
        int usage=sc.nextInt();
        double charge = 0;
        double rebate = 0;
        double levy = 0;
        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }
        if (usage < 15) {
            rebate = 100;
        }
        else if (usage > 60) {
            levy = charge * 0.12;
        }
        double total = charge - rebate + levy;
        System.out.printf("Usage Charge: Rs %.2f", charge);

        if (usage < 15) {
            System.out.printf(" | Rebate: Rs %.2f", rebate);
        }
        else if (usage > 60) {
            System.out.printf(" | Levy (12%%): Rs %.2f", levy);
        }
        System.out.printf(" | Total: Rs %.2f%n", total);
    }
}
