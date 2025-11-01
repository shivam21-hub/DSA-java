package ARRAY2D;

import java.util.Scanner;

public class PASCALTRIANGLE {
    static void Printmatrix(int[][] matrix) {
        for (int[] ints : matrix) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();
        }
    }
    static int[][] Pascal(int n){
        int[][] ans = new int[n][];
        for(int i=0;i<n;i++){
            ans[i] = new int[i+1];
            ans[i][0] = ans[i][i] = 1;
            for(int j=1;j<i;j++){
                ans[i][j] = ans[i-1][j] + ans[i-1][j-1];
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int[][] ans = Pascal(n);
        Printmatrix(ans);
    }
}
