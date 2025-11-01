package ARRAY2D;

import java.util.Scanner;

public class SpiralOrder {
    static void PrintArray(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
static void SpiralOrder(int[][] arr ,int r , int c) {
        int toprow = 0 , bottomrow = r-1 , leftcol= 0 , rightcol = c-1;
        int totalelements = 0;

        while (totalelements < r * c){
            // toprow -> leftcol to rightcol
            for(int j = leftcol ; j <= rightcol && totalelements < r*c ;j++){
                System.out.print(arr[toprow][j]+" ");
                totalelements++;
            }
            toprow++;

            // rightcol -> toprow to bottomrow
            for(int i=toprow ; i<=bottomrow && totalelements < r*c ;i++){
                System.out.print(arr[i][rightcol] +" ");
                totalelements++;
            }
            rightcol--;

            // bottomrow -> rightcol to leftcom
            for(int j = rightcol ; j>=leftcol && totalelements <r*c ;j--){
                System.out.print(arr[bottomrow][j]+" ");
                totalelements++;
            }
            bottomrow--;

            // leftcol -> bottomrow to toprow
            for (int i=bottomrow;i>=toprow && totalelements <r*c ;i--){
                System.out.print(arr[i][leftcol]+" ");
                totalelements++;
            }
            leftcol++;
        }
   }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter No. of  Rows and Columns of  matrix: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int[][] arr = new int[r1][c1];
        System.out.println("Enter Elements of Matrix:  ");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Input Matrix");
        PrintArray(arr);
        System.out.println("Spiral Order: ");
        SpiralOrder(arr , r1 , c1);
    }
}
