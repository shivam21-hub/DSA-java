package ARRAY2D;

import java.util.Scanner;

public class MATRIXofSPIRALorder {
    static void Printmaxrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int[][] MatrixSpiralOrder(int n) {
        int[][] matrix = new int[n][n];

        int toprow = 0 , bottomrow = n-1 , leftcol= 0 , rightcol = n-1;
        int current = 1;

        while (current <= n*n){
            // toprow -> leftcol to rightcol
            for(int j = leftcol ; j <= rightcol && current <= n*n ;j++){
                matrix[toprow][j] = current;
                current++;
            }
            toprow++;

            // rightcol -> toprow to bottomrow
            for(int i=toprow ; i<=bottomrow && current <= n*n ;i++){
                matrix[i][rightcol] = current;
                current++;
            }
            rightcol--;

            // bottomrow -> rightcol to leftcom
            for(int j = rightcol ; j>=leftcol && current <= n*n ;j--){
                matrix[bottomrow][j] = current;
                current++;
            }
            bottomrow--;

            // leftcol -> bottomrow to toprow
            for (int i=bottomrow;i>=toprow && current <= n*n ;i--){
                matrix[i][leftcol] = current;
                current++;
            }
            leftcol++;
    }
        return matrix;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int[][] matrix = MatrixSpiralOrder(n);
        Printmaxrix(matrix);

    }
}
