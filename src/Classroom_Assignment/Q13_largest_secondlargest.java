package Classroom_Assignment;
import java.util.Scanner;
public class Q13_largest_secondlargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();
        if (number <= 0) {
            System.out.println("Enter a positive number");
            sc.close();
            return;
        }
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        while (number != 0) {
            digits[index] =  number % 10;
            number = number / 10;
            index++;
            if (index == maxDigit) {
                break;
            }
        }
        int largest = 0;
        int secondLargest = 0;
        boolean foundSecond = false;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                if (i != 0) {
                    secondLargest = largest;
                    foundSecond = true;
                }
                largest = digits[i];
            } else if (digits[i] < largest &&
                    (!foundSecond || digits[i] > secondLargest)) {
                secondLargest = digits[i];
                foundSecond = true;
            }
        }
        System.out.println("Largest digit = " + largest);
        if (foundSecond) {
            System.out.println("Second largest digit = " + secondLargest);
        } else {
            System.out.println("No second largest distinct digit");
        }
        sc.close();
    }
}
