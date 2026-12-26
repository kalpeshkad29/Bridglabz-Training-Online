import java.util.Scanner;
public class Employee {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Salary: ");
        double Salary=sc.nextDouble();
        System.out.print("Enter years of Service: ");
        int service=sc.nextInt();
        double bonus=0.0;
        if ( service>5){
            bonus=Salary*0.05;
        }
        System.out.println("The Bonus amount is "+ bonus+ " Rs");
        sc.close();
    }
}
