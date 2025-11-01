package ARRAY2D;

import java.util.Scanner;

public class RectangleSum {
    // Brute Force method
    static int Findsum1(int[][] arr , int l1 , int r1 , int l2 , int r2){
        int sum =0;
        for(int i=l1;i<=l2;i++){
            for(int j=r1;j<=r2;j++){
                sum += arr[i][j];
            }
        }

        return sum;
    }
    // caluclate row and column wise prefix sum

    static void FindPrefixSum(int[][] matrix){
        int r = matrix.length;
        int c = matrix[0].length;
        // traverse Horizontally to calculatee row- wise prefix sum
        for(int i = 0;i<r;i++){
            for(int j=1;j<c;j++){
                matrix[i][j] += matrix[i][j-1];
            }
        }
        // traverse vertically  to calculatee column- wise prefix sum
        for(int j=0;j<c;j++){
            for(int i=1;i<r;i++){
                matrix[i][j] += matrix[i-1][j];
            }
        }
    }

    // USING PREFIX SUM METHOD

    static int Findsum2(int[][] matrix , int l1 , int r1 , int l2 , int r2){
        int sum = 0;
        FindPrefixSum(matrix);

        for(int i=l1;i<=l2;i++){
            if(r1 >= 1)
            sum += matrix[i][r2] - matrix[i][r1-1];
            else
                sum += matrix[i][r2];
        }
        return sum;
    }

    static int Findsum3(int[][] matrix , int l1 , int r1 , int l2 , int r2){
        int ans = 0 , sum = 0 , up = 0 , left = 0 , leftup = 0;
        FindPrefixSum(matrix);

        sum = matrix[l2][r2];
        if(r1 >= 1)
        left = matrix[l2][r1-1];
        if(l1 >= 1)
        up = matrix[l1-1][r2];
        if(l1 >= 1 && r1 >= 1)
        leftup = matrix[l1-1][r1-1];

        ans = sum - up -left + leftup;

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter No. of  Rows and Columns of  matrix: ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] matrix = new int[r][c];
        System.out.println("Enter Elements of Matrix:  ");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
            System.out.println("Enter Rectangle Boundaries l1 , r1 , l2 , r2 ");
            int l1 = sc.nextInt();
            int r1 = sc.nextInt();
            int l2 = sc.nextInt();
            int r2 = sc.nextInt();
        System.out.println("Rectangle Sum "+ Findsum1(matrix , l1 , r1 , l2 , r2));
        System.out.println("Rectangle Sum "+ Findsum3(matrix , l1 , r1 , l2 , r2));
    }
}
