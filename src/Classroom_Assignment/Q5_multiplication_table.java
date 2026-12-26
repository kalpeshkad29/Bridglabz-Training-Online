package Classroom_Assignment;
import java.util.Scanner;
public class Q5_multiplication_table {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter number: ");
        int number=sc.nextInt();
        for(int i=6;i<10;i++){
            System.out.println(number+" * "+i+" = "+number*i);
        }
        sc.close();
    }
}
