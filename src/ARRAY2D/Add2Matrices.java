package ARRAY2D;

import java.util.Scanner;

public class Add2Matrices {
    static void PrintArray(int[][] matrix){
        for(int i=0;i< matrix.length;i++){
            for(int j=0;j< matrix[i].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void Sum2Matrices(int[][] arr , int r1 ,int c1,int[][]brr , int r2, int c2){
        if(r1 != r2 || c1 != c2){
            System.out.println("Wrong Input - Addition not Possible");
            return ;
        }

        int[][] sum = new int[r1][c1];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                sum[i][j] = arr[i][j] + brr[i][j];
            }
        }
        System.out.println("Sum of Matrix 1 and Matrix 2 ");
        PrintArray(sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter No. of  Rows and Columns of 1st matrix: ");
        int r1 = sc.nextInt();;
        int c1 = sc.nextInt();
        int[][] arr = new int[r1][c1];
        System.out.println("Enter Elements of Matrix:  ");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter No. of  Rows and Columns of 2nd matrix: ");
        int r2 = sc.nextInt();;
        int c2 = sc.nextInt();
        int[][] brr = new int[r2][c2];
        System.out.println("Enter Elements of Matrix:  ");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                brr[i][j] = sc.nextInt();
            }
        }
        System.out.println("MATRIX 1ST");
        PrintArray(arr);
        System.out.println("MATRIX 2ND");
        PrintArray(brr);
        Sum2Matrices(arr ,r1 , c1 , brr , r2 , c2 );
    }
}
