package Practice;

import java.util.Scanner;

public class SpiralOrder {
    static void Printmatrix(int[][] mat){
        for(int i=0;i< mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void SpiralOrder(int[][] mat , int r, int c){
        int toprow = 0, bottomrow = r-1, leftcol = 0, rightcol = c-1;
        int totalelement = 0;
        while (totalelement < r*c){
            // top row
            for(int j=leftcol;j<= rightcol && totalelement < r*c;j++){
                System.out.print(mat[toprow][j]+" ");
                totalelement++;
            }
            toprow++;
            // right column
            for(int i=toprow ; i<=bottomrow && totalelement< r*c;i++){
                System.out.print(mat[i][rightcol]+" ");
                totalelement++;
            }
            rightcol--;
            // bottom row
            for(int j=rightcol;j>=leftcol && totalelement<r*c ;j--){
                System.out.print(mat[bottomrow][j]+" ");
                totalelement++;
            }
            bottomrow--;
            // left column
            for(int i=bottomrow;i>=toprow && totalelement < r*c;i--){
                System.out.print(mat[i][leftcol]+" ");
                totalelement++;
            }
            leftcol++;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and columns ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[r][c];
        System.out.println("Enter Elements ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println("input matrix");
        Printmatrix(mat);
        System.out.println("Spiral Order:");
        SpiralOrder(mat , r , c);
    }
}
