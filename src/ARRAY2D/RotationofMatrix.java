package ARRAY2D;

import java.util.Scanner;

public class RotationofMatrix {
    static void PrintArray(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void TransposeinPlace(int[][] arr ,int r1 , int c1){
        for(int i=0;i<c1;i++){
            for(int j=i;j<r1;j++){
                // Swap arr[i][j] ans arr[j][i]
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
    }
    static void ReverseArray(int[] arr){
            int i =0, j= arr.length-1;
            while(i<j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
    }
    static void Rotationby90(int[][] arr ,int n){
        TransposeinPlace(arr , n , n);

        // REVERSE EACH ROWS
        for(int i=0;i<n;i++){
                ReverseArray(arr[i]);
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
        Rotationby90(arr , r1);
        System.out.println("Rotated Matrix: ");
        PrintArray(arr);
    }
}
