import java.util.Scanner;
public class Sum_of_numbers {
    public static void main (String [] args){
        Scanner sc=new Scanner(System.in);
        double total=0.0;
        System.out.print("enter number: ");
        double number=sc.nextDouble();
        while (number!=0){
            total+=number;
            System.out.print("Enter number: ");
            number=sc.nextDouble();
        }
        System.out.println("the sum is "+total);
        sc.close();
    }
}
