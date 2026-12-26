package Classroom_Assignment;
import java.util.Scanner;
public class Q2_Odd_Even {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int[] numbers=new int[5];
        for(int i=0;i<numbers.length;i++){
            System.out.print("enter number "+(i+1)+ " : ");
            numbers[i]=sc.nextInt();
        }
        for (int i=0;i<numbers.length;i++){
            if(numbers[i]>0){
                if(numbers[i]%2==0){
                    System.out.print(numbers[i]+" is Positive and even");
                }
                else{
                    System.out.println(numbers[i]+" is Positive and odd");
                }
            }
            else if (numbers[i]<0){
                System.out.println(numbers[i]+ " is negative");
            }
            else{
                System.out.println(numbers[i]+ " is zero");
            }
        }
        sc.close();
    }
}
