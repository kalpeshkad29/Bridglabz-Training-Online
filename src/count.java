import java.util.Scanner;
public class count {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a countdown number: ");
        int counter = sc.nextInt();
        while (counter>=1){
            System.out.print(counter);
            counter--;
        }
        sc.close();
    }
}
