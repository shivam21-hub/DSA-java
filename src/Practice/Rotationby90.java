package Practice;

import java.util.Scanner;

public class Rotationby90 {
    static void Printmatrix(int[][] matrix) {
        for (int[] ints : matrix) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();
        }
    }
    static void transpose(int[][] mat , int r1 , int c1){
        for(int i=0;i<c1;i++){
            for(int j=i;j<r1;j++){
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
    }
    static void reverse(int[] mat){
        int i = 0, j= mat.length -1;
        while (i < j){
            int temp = mat[i];
            mat[i] = mat[j];
            mat[j]= temp;
            i++;
            j--;
        }
    }
    static void rotation(int[][] mat , int n){
        transpose(mat , n , n);
        for(int i=0;i<n;i++){
            reverse(mat[i]);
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
        rotation(arr , r1);
        System.out.println("rotated matrix;");
        Printmatrix(arr);
    }
}

