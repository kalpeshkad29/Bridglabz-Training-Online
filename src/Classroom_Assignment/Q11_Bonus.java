package Classroom_Assignment;
import java.util.Scanner;
public class Q11_Bonus {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double[] salary=new double[10];
        double[] yearsOfService=new double[10];
        double[] bonus=new double[10];
        double[] newSalary= new double[10];

        double totalbonus=0.0;
        double totalOldSalary=0.0;
        double totalNewSalary=0.0;

        for(int i=0;i<salary.length;i++){
            System.out.println("Emplyee "+ (i+1));
            System.out.print("Enter Salary: ");
            salary[i]=sc.nextDouble();
            System.out.print("Enter Years of Service: ");
            yearsOfService[i]=sc.nextDouble();

            if(salary[i]<0 || yearsOfService[i]<0){
                System.out.print("Invalid input");
            }
        }
        for (int i=0;i<salary.length;i++){
            if(yearsOfService[i]>5){
                bonus[i]=salary[i]*0.05;
            }
            else{
                bonus[i]=salary[i]*0.02;
            }
            newSalary[i]=salary[i]+bonus[i];
            totalbonus+=bonus[i];
            totalOldSalary+=salary[i];
            totalNewSalary+=newSalary[i];
        }
        System.out.println("Total Bonus is: "+totalbonus);
        System.out.println("Total Old Salary is: "+totalOldSalary);
        System.out.println("Total New Salary is: "+totalNewSalary);
        sc.close();
    }
}
