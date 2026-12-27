package Classroom_Assignment;
import java.util.Scanner;
public class Q16_BMI {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int person=sc.nextInt();
        double[] weight= new double[person];
        double[] height= new double[person];
        double[] BMI= new double[person];
        String[] status=new String[person];

        for(int i=0;i<person;i++){
            System.out.println("Enter details of person "+(i+1));
            System.out.print("Enter height of person "+(i+1)+" : ");
            height[i]=sc.nextDouble();
            System.out.print("Enter weight of person "+(i+1)+" : ");
            weight[i]=sc.nextDouble();
        }
        for(int i=0;i<person;i++){
            BMI[i]=weight[i]/((height[i]/100)*(height[i]/100));
            if(BMI[i]<=18.4){
                status[i]="underweight";
            }
            else if(BMI[i]>=18.5 && BMI[i]<=24.9){
                status[i]="Normal";
            }
            else if(BMI[i]>=25 && BMI[i]<=39.9) {
                status[i] = "Overweight";
            }
            else{
                status[i]="Obese";
            }
        }
        for(int i=0;i<person;i++){
            System.out.println("person "+(i+1));
            System.out.println("Weight: "+weight[i]);
            System.out.println("Height: "+height[i]);
            System.out.println("BMI: "+BMI[i]);
            System.out.println("Status: "+status[i]);
        }
        sc.close();
    }
}
