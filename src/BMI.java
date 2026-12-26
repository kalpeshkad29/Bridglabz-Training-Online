import java.util.Scanner;
public class BMI {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Weight in Kg: ");
        double weight=sc.nextDouble();
        System.out.print("Enter Height in cm: ");
        double height=sc.nextDouble();
        double BMI=weight/((height/100)*(height/100));
        if (BMI<=18.4){
            System.out.println(BMI+ " Underweight");
        }
        else if(BMI>=18.5 && BMI<=24.9){
            System.out.println(BMI+ " Normal");
        }
        else if(BMI>=25 && BMI<=39.9) {
            System.out.println(BMI+ " Overweight");
        }
        else if(BMI>=40) {
            System.out.println(BMI+ " Obese");
        }
        sc.close();
    }
}
