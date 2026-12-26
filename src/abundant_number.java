import java.util.Scanner;
public class abundant_number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number=sc.nextInt();
        int sum=0;
        for (int i=1;i<number;i++){
            if(number%i==0){
                sum+=i;
            }
        }
        if(sum>number){
            System.out.print("Abundant Number");
        }
        else{
            System.out.print("Not a Abundant Number");
        }
        sc.close();
    }
}
