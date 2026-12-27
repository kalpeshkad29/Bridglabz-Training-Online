package Classroom_Assignment;
import java.util.Scanner;
public class Q9_2DArray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows=sc.nextInt();
        System.out.print("Enter number of columns: ");
        int columns=sc.nextInt();
        int [][]matrix=new int [rows][columns];
        int[] array= new int[rows*columns];
        System.out.println("Enter matrix elements: ");
        for(int i=0; i<rows;i++){
            for(int j=0;j<columns;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        int index=0;
        for (int i=0;i<rows;i++){
            for(int j =0;j<columns;j++){
                array[index]=matrix[i][j];
                index++;
            }
        }
        System.out.println("1D array: ");
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
        sc.close();
    }
}
