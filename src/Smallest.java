import java.util.Scanner;
public class Smallest {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.print("Enter first number: ");
        int number1 = sc.nextInt();
        System.out.print("enter second number: ");
        int number2 =sc.nextInt();
        System.out.print("enter third number: ");
        int number3 = sc.nextInt();
        boolean issmallest = number1<number2 && number1<number3;
        System.out.println("Is the first number smallest? "+issmallest);
        sc.close();
    }
}
