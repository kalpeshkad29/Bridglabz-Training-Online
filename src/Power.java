import java.util.Scanner;
public class Power {
    public static void  main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter number: ");
        int number = sc.nextInt();
        System.out.print("enter power: ");
        int power = sc.nextInt();
        int result=1;
        if (number>0 && power>0){
            for (int i=0;i<power;i++){
                result*=number;
            }
            System.out.println(number+" raised to the "+ power+" is "+ result);
        }
        else{
            System.out.print("Enter positive number");
        }
        sc.close();
    }
}
