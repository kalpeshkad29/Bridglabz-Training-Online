import java.util.Scanner;
public class Distance_travel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = sc.nextLine();

        System.out.print("Enter intermediate city: ");
        String viaCity = sc.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = sc.nextLine();

        System.out.print("Enter distance from starting city to via city: ");
        double fromToVia = sc.nextDouble();

        System.out.print("Enter distance from via city to destination: ");
        double viaToFinalCity = sc.nextDouble();

        System.out.print("Enter first journey time in hours: ");
        double time1 = sc.nextDouble();

        System.out.print("Enter second journey time in hours: ");
        double time2 = sc.nextDouble();

        double totalDistance = fromToVia + viaToFinalCity;
        double totalTime = time1 + time2;
        System.out.println(name + " travelled from " + fromCity
                + " to " + toCity + " via " + viaCity
                + ". Total distance is " + totalDistance
                + " miles and total time taken is "
                + totalTime + " hours.");
        sc.close();
    }
}
