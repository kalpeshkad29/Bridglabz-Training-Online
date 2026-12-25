import java.util.Scanner;
public class pounds_to_kg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter weight in pounds: ");
        double weight = sc.nextDouble();
        double kilograms = weight / 2.2;
        System.out.println("The weight of the person in pound is "
                + weight + " and in kg is " + kilograms);
        sc.close();
    }
}
