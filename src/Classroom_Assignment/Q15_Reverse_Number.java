package Classroom_Assignment;
import java.util.Scanner;
public class Q15_Reverse_Number {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number; ");
        int number = sc.nextInt();
        int temp=number;
        int count=0;
        while(temp!=0){
            temp=temp/10;
            count++;
        }
        int[] digits=new int[count];
        int[] reverse=new int[count];
        temp=number;
        for(int i =count-1;i>=0;i--){
            digits[i]=temp%10;
            temp=temp/10;
         }
         for(int i=0;i<count;i++){
             reverse[i]=digits[count-1-i];
         }
         System.out.print("Reverse numbers are: ");
         for(int i=0;i<count;i++){
             System.out.print(reverse[i]);
         }
         sc.close();
    }
}
