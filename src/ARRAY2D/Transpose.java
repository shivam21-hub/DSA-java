package ARRAY2D;

import java.util.Scanner;

public class Transpose {
    static void PrintArray(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    // WITH USING EXTRA ARRAY
    static int[][] Transpose(int[][] arr , int r1 , int c1){
        int[][] ans = new int[c1][r1];
        for(int i=0;i<c1;i++){
            for(int j=0;j<r1;j++){
                ans[i][j] = arr[j][i];
            }
        }
        return ans;
    }
    // WITHOUT USING EXTRA ARRAY
    static void TransposeinPlace(int[][] arr , int r1 , int c1){
        for(int i=0;i<c1;i++){
            for(int j=i;j<r1;j++){
                // Swap arr[i][j] ans arr[j][i]
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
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
            System.out.println("The Matrix is: ");
            PrintArray(arr);
            System.out.println("The Transpose of Matrix: ");
//            int[][] ans = Transpose(arr , r1 , c1);
//            PrintArray(ans);
        TransposeinPlace(arr , r1 , c1);
        PrintArray(arr);
        }
    }

