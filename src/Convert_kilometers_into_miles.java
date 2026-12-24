import java.util.Scanner;
public class Convert_kilometers_into_miles {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter distance in kilometers: ");
        double kilometers=sc.nextDouble();
        double miles=kilometers*0.62137;
        System.out.println("Distance in miles is "+miles+" miles");
        sc.close();
    }
}
