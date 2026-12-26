package Classroom_Assignment;
import java.util.Scanner;
public class Q6_Players_height {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        double[] heights=new double[11];
        double sum=0.0;
        for(int i =0;i<heights.length;i++){
            System.out.print("enter height of player "+ (i+1)+" : ");
            heights[i]=sc.nextDouble();
        }
        for(int i=0;i<heights.length;i++){
            sum=sum+heights[i];
        }
        double mean=sum/heights.length;
        System.out.println("the mean height is "+ mean);
        sc.close();
    }
}
