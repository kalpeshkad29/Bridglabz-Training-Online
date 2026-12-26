import java.util.Scanner;
public class Harshad_Number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number=sc.nextInt();
        int original=number;
        int sum=0;
        while(original>0){
            int digit=original%10;
            sum+=digit;
            original=original/10;
        }
        if (number>0 && number%sum==0){
            System.out.println("Harshad Number");
        }
        else{
            System.out.println("not a Harshad Number");
        }
        sc.close();
    }
}
