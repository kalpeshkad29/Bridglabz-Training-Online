import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter year: ");
        int year= sc.nextInt();
        if(year<1582){
            System.out.print("enter year greater than 1582");
        }
        else if (year%4==0) {
            System.out.print("It is a leap year");
        }
        else if(year%100==0){
            System.out.print("It is not a leap year");
        }
        else if (year%400==0){
            System.out.print("It is a leap year");
        }
        else{
            System.out.print("It is not a leap year");
        }
        sc.close();
    }
}
