import java.util.Scanner;
public class multiples {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number =sc.nextInt();
        if (number>0 && number<99){
            System.out.println("the multiples of number are: ");
            for (int i=99;i>=1;i--){
                if (i%number==0){
                    System.out.println(i);
                    continue;
                }
            }
        }
        else{
            System.out.println("Enter a positive number below 100");
        }
        sc.close();
    }
}
