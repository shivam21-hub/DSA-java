package ARRAY2D;

import java.util.Scanner;

public class Basics {
    static void PrintArray(int[][] arr){
        for(int i=0;i< arr.length;i++){
            for(int j=0;j< arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //int[][] arr = {{1,2,3},{4,5,6},{7,8,9,12,34}};
        System.out.println("Enter No. of  Rows: ");
        int n = sc.nextInt();
        System.out.println("Enter No. of Columns: ");
        int m = sc.nextInt();
        int[][] arr = new int[n][m];
        System.out.println("Enter "+n*m+" Elements of Array:  ");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        PrintArray(arr);
    }
}
