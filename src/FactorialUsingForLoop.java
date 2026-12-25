import java.util.Scanner;
public class FactorialUsingForLoop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number= sc.nextInt();
        int factorial=1;
        for(int i=1;i<=number;i++){
            factorial*=i;
        }
        System.out.println("the factorial is "+ factorial);
        sc.close();
    }
}
