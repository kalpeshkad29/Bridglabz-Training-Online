import java.util.Scanner;
public class odd_and_even {
    public static void main(String[] arg){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter number: ");
        int number=sc.nextInt();
        if(number>0){
            for (int i=1;i<=number;i++){
                if(i%2==0){
                    System.out.println(i+" is even number: ");
                }
                else{
                    System.out.println(i+" is odd number");
                }
            }
        }
        else{
            System.out.println("it is not a natural number");
        }
        sc.close();
    }
}
