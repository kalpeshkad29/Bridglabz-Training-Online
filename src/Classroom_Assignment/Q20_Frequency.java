package Classroom_Assignment;
import java.util.Scanner;
public class Q20_Frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int temp = number;
        int count = 0;
        do {
            count++;
            temp = temp / 10;
        } while (temp != 0);
        int[] digits = new int[count];
        int[] frequency = new int[10];
        temp = number;
        for (int i = 0; i < count; i++) {
            digits[i] = Math.abs(temp % 10);
            temp = temp / 10;
        }
        for (int i = 0; i < count; i++) {
            frequency[digits[i]]++;
        }
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Frequency of " + i + " is " + frequency[i]);
            }
        }
        sc.close();
    }
}
