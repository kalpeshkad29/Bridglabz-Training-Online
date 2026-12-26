import java.util.Scanner;
public class armstrong {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int number=sc.nextInt();
        int original=number;
        int sum=0;
        while(original>0){
            int digit=original%10;
            sum=sum+digit*digit*digit;
            original=original/10;
        }
        if (number==sum){
            System.out.print("It is a Armstrong number");
        }
        else{
            System.out.print("It is not a Armstrong number");
        }
        sc.close();
    }
}
