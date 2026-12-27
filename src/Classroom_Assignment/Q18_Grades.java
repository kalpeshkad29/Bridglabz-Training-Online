package Classroom_Assignment;
import java.util.Scanner;
public class Q18_Grades {
    public static void  main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of Students: ");
        int students=sc.nextInt();
        double[] physics= new double[students];
        double[] chemistry= new double[students];
        double[] maths= new double[students];
        double[] percentage= new double[students];
        char[] grades=new char[students];

        for(int i=0;i<students;i++){
            System.out.println("Details of Student "+(i+1));
            System.out.print("Enter marks of Physics of student "+(i+1)+" : ");
            physics[i]=sc.nextDouble();
            System.out.print("Enter marks of Chemistry of student "+(i+1)+" : ");
            chemistry[i]=sc.nextDouble();
            System.out.print("Enter marks of Maths of student "+(i+1)+" : ");
            maths[i]=sc.nextDouble();
            if(physics[i]<0 || chemistry[i]<0 || maths[i]<0 ||physics[i]>100 || chemistry[i]>100 || maths[i]>100 ) {
                System.out.print("Invalid marks");
                i--;
                continue;
            }
        }
        for(int i=0;i<students;i++) {
            percentage[i] = (physics[i] + chemistry[i] + maths[i]) / 3;
            if (percentage[i]>= 80) {
                grades[i] = 'A';
            }
            if (percentage[i] >= 70 && percentage[i] <= 79) {
                grades[i] = 'B';
            }
            if (percentage[i] >= 60 && percentage[i] <= 69) {
                grades[i] = 'C';
            }
            if (percentage[i] >= 50 && percentage[i] <= 59) {
                grades[i] = 'D';
            }
            if (percentage[i] >= 40 && percentage[i] <= 49) {
                grades[i] = 'E';
            }
            else {
                grades[i] = 'F';
            }
        }
        for(int i=0;i<students;i++){
            System.out.println("Student "+(i+1));
            System.out.println("Marks of Physics of Student "+(i+1)+ " are: "+physics[i]);
            System.out.println("Marks of Chemistry of Student "+(i+1)+ " are: "+chemistry[i]);
            System.out.println("Marks of Maths of Student "+(i+1)+ " are: "+maths[i]);
            System.out.println("percentage of Student "+(i+1)+ " are: "+percentage[i]);
            System.out.println("Grade of Student "+(i+1)+ " is: "+grades[i]);
        }
        sc.close();
    }
}
