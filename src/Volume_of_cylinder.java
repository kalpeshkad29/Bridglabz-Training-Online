import java.util.Scanner;
public class Volume_of_cylinder {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter radius: ");
        int radius=sc.nextInt();
        System.out.print("Enter height: ");
        int height=sc.nextInt();
        double volume = Math.PI*radius*radius*height;
        System.out.println("The volume of Cylinder is "+ volume);
        sc.close();
    }
}
