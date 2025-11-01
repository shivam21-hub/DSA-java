package ARRAY2D;

import java.util.Scanner;

public class MatrixMultiplication {
    static void PrintArray(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void MatrixMultiplication(int[][] arr ,int r1 ,int c1 , int[][] brr ,int r2 ,int c2){
        if(c1 != r2){
            System.out.println("Matrix Multiplication not Possible: ");
            return;
        }
        int[][] res = new int[r1][c2];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                for(int k=0;k<c1;k++){
                    // res[i][j] = ith row of arr and jth column of brr
                    res[i][j] +=  arr[i][k] * brr[k][j];
                }
            }
        }
        System.out.println("The Resultant Matrix: ");
        PrintArray(res);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter No. of  Rows and Columns of 1st matrix: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int[][] arr = new int[r1][c1];
        System.out.println("Enter Elements of Matrix:  ");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter No. of  Rows and Columns of 2nd matrix: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        int[][] brr = new int[r2][c2];
        System.out.println("Enter Elements of Matrix:  ");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                brr[i][j] = sc.nextInt();
            }
        }
        System.out.println("MATRIX 1ST");
        PrintArray(arr);
        System.out.println("MATRIX 2ND");
        PrintArray(brr);
        MatrixMultiplication(arr , r1 , c1 , brr , r2 , c2);
    }
}
