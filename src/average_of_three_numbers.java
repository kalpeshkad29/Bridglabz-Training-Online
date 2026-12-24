import java.util.Scanner;
public class average_of_three_numbers {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter First number: ");
        double a=sc.nextDouble();
        System.out.print("Enter Second number: ");
        double b=sc.nextDouble();
        System.out.print("Enter Third number: ");
        double c=sc.nextDouble();
        double average=(a+b+c)/3;
        System.out.println("The average of three numbers is "+average);
        sc.close();
    }
}
