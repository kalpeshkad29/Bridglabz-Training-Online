package Classroom_Assignment;
import java.util.Scanner;
public class Q4_Sum_of_numbers {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        double[] numbers=new double[10];
        double total=0.0;
        int index=0;
        while (true){
            if (index==10){
                break;
            }
            System.out.print("enter number: ");
            double number=sc.nextDouble();
            if(number<0){
                break;
            }
            numbers[index]=number;
            index++;
        }
        System.out.println("entered numbers are: ");
        for (int i=0;i<index;i++){
            System.out.println(numbers[i]);
            total+=numbers[i];
        }
        System.out.println("The total sum is: "+total);
        sc.close();
    }
}
