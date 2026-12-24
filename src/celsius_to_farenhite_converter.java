import java.util.Scanner;
public class celsius_to_farenhite_converter {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter temperature in celsius: ");
        double celsius=sc.nextDouble();
        double Farenhite= (celsius * 9/5)+32;
        System.out.println("temperature in farenhite is "+Farenhite);
        sc.close();
    }
}
