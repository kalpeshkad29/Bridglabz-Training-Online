import java.util.Scanner;
public class Q4_ParcelPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Is parcel fragile (Yes/No): ");
        boolean fragile = sc.nextLine().equalsIgnoreCase("Yes");

        System.out.print("Is parcel perishable (Yes/No): ");
        boolean perishable = sc.nextLine().equalsIgnoreCase("Yes");

        System.out.print("Is express delivery (Yes/No): ");
        boolean express = sc.nextLine().equalsIgnoreCase("Yes");

        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();
        int score = 0;
        String tier;
        if (fragile) {
            score += 40;
        }
        if (perishable) {
            score += 50;
        }
        if (express) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        }
        else if (score >= 40) {
            tier = "Tier-2 Fast";
        }
        else {
            tier = "Tier-3 Standard";
        }
        System.out.println("Priority Score: " + score + " | Tier: " + tier);
        sc.close();
    }
}