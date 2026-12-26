import java.util.Scanner;
public class youngest_and_tallest {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Amar's age: ");
        int amarAge=sc.nextInt();

        System.out.print("Enter Akbar's age: ");
        int akbarAge=sc.nextInt();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge=sc.nextInt();

        System.out.print("Enter Amar's height: ");
        double amarHeight=sc.nextInt();

        System.out.print("Enter Akbar's height: ");
        double akbarHeight=sc.nextInt();

        System.out.print("Enter Anthony's height: ");
        double anthonyHeight=sc.nextInt();

        if (amarAge<akbarAge && amarAge<anthonyAge){
            System.out.println("Amar is youngest");
        }
        if (akbarAge<amarAge && akbarAge<anthonyAge) {
            System.out.println("Akbar is youngest");
        }
        if (anthonyAge<akbarAge && anthonyAge<amarAge) {
            System.out.println("Anthony is youngest");
        }
        if (amarHeight>=akbarHeight && amarHeight>=anthonyHeight){
            System.out.println("Amar is tallest");
        }
        if (akbarHeight>=amarHeight && akbarHeight>=anthonyHeight) {
            System.out.println("Akbar is tallest");
        }
        if (anthonyHeight>=akbarHeight && anthonyHeight>=amarHeight) {
            System.out.println("Anthony is tallest");
        }
        sc.close();
    }
}
