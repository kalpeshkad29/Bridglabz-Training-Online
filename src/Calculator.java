import java.util.Scanner;
public class Calculator {
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter first number: ");
        double first= sc.nextDouble();
        System.out.print("enter second number: ");
        double second= sc.nextDouble();
        System.out.print("Enter Opeartor (+,-,*,/): ");
        String op =sc.next();
        switch (op) {
            case "+":
                System.out.println("Result = " + (first + second));
                break;
            case "-":
                System.out.println("Result = " + (first - second));
                break;
            case "*":
                System.out.println("Result = " + (first * second));
                break;
            case "/":
                if (second != 0) {
                    System.out.println("Result = " + (first / second));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;
            default:
                System.out.println("Invalid operator");
        }
        sc.close();
    }
}
