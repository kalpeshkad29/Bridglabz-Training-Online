import java.util.Scanner;
public class Cm_to_inches {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your height in centimeters: ");
        double height=sc.nextDouble();
        double inches=height/2.54;
        double feet= inches/12;
        System.out.printf("Your height in cm is %.2f while in feet is %.2f " +
                "and in inches is %.2f",height,feet,inches);
        sc.close();
    }
}
