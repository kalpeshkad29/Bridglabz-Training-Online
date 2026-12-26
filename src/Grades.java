import java.util.Scanner;
public class Grades {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter marks of Physics: ");
        double Physics= sc.nextDouble();

        System.out.print("Enter marks of Chemistry: ");
        double Chemistry= sc.nextDouble();

        System.out.print("Enter marks of Physics: ");
        double Maths= sc.nextDouble();

        double percentage=(Physics+Chemistry+Maths)/3;

        if (percentage<=39){
            System.out.print("Your Average marks are "+percentage+" Grade is R and Remark=Remedial Standards");
        }
        else if (percentage>=40 &&percentage<=49){
            System.out.print("Your Average marks are "+percentage+
                    " Grade is E and Remark=Level-1,too below agency-normalised standards");
        }
        else if (percentage>=50 && percentage<=59){
            System.out.print("Your Average marks are "+percentage+
                    " Grade is D and Remark=Level-1,well below agency-normalised standards");
        }
        else if (percentage>=60 && percentage<=69){
            System.out.print("Your Average marks are "+percentage+
                    " Grade is C and Remark=Level-2, below but approaching agency-normalised standards");
        }
        else if (percentage>=70 && percentage<=79){
            System.out.print("Your Average marks are "+percentage+
                    " Grade is B and Remark=Level-3, at agency-normalised standards");
        }
        else{
            System.out.print("Your Average marks are "+percentage+
                    " Grade is A and Remark=Level-4, above agency-normalised standards");
        }
        sc.close();

    }
}
