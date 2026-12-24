import java.util.Scanner;
public class Perimeter_of_rectangle {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter length: ");
        double length=sc.nextDouble();
        System.out.print("Enter breadth: ");
        double breadth=sc.nextDouble();
        double Perimeter=2*(length + breadth);
        System.out.print("perimeter of rectangle is "+ Perimeter);
        sc.close();
    }
}
