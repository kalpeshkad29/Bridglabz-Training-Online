import java.util.Scanner;
public class area_of_triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base in cm: ");
        double base = sc.nextDouble();
        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();
        double areaCm = 0.5 * base * height;
        double areaInches = areaCm / (2.54 * 2.54);
        System.out.printf("Area of triangle in square inches is %.2f and square centimeters is %.2f",
                areaInches, areaCm);
        sc.close();
    }
}
