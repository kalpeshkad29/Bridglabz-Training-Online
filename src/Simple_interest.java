import java.util.Scanner;
public class Simple_interest {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter principal: ");
        double principal=sc.nextDouble();
        System.out.print("Enter rate: ");
        double rate=sc.nextDouble();
        System.out.print("Enter time: ");
        double time=sc.nextDouble();
        double Simple_interest=(principal*rate*time)/100;
        System.out.println("The simple interest is "+ Simple_interest);
        sc.close();
    }
}
