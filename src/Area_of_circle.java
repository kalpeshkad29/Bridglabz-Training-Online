import java.util.Scanner;
public class Area_of_circle {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter radius of circle: ");
        double radius=sc.nextDouble();
        double area= Math.PI*radius*radius;
        System.out.println("the area of circle is "+ area + " m-sq.");
        sc.close();
    }
}
