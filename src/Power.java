import java.util.Scanner;
public class Power {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter base: ");
        double base=sc.nextDouble();
        System.out.print("Enter exponent: ");
        double exponent=sc.nextDouble();
        Double Power = Math.pow(base,exponent);
        System.out.println("The power is " + Power);
        sc.close();
    }
}
