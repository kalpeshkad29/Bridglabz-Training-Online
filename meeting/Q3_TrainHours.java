import java.util.Scanner;
public class Q3_TrainHours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter departure hour: ");
        int hour = sc.nextInt();
        System.out.print("Enter departure minute: ");
        int minute = sc.nextInt();
        System.out.print("Enter travel duration in minutes: ");
        int duration = sc.nextInt();

        int total = (hour * 60) + minute + duration;
        int days = total / 1440;
        int remaining = total % 1440;
        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;

        System.out.printf("Arrival Time: %02d:%02d", arrivalHour, arrivalMinute);
        if (days == 1) {
            System.out.print(" (+1 day)");
        }
        else if (days > 1) {
            System.out.print(" (+" + days + " days)");
        }
        sc.close();
    }
}
