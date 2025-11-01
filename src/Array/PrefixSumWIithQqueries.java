package Array;

import java.util.Scanner;

public class PrefixSumWIithQqueries {
//    static void PrintArray(int[] arr) {
//        int n = arr.length;
//        for (int j : arr) {
//            System.out.print(j + " ");
//        }
//        System.out.println();
//    }
    static int[] PrefixSum(int[] arr){
        for(int i=1;i< arr.length;i++){
            arr[i] = arr[i] + arr[i-1];
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array:");
        int n = sc.nextInt();
        int[] arr = new int[n+1];

        System.out.println("Enter Elements of Array:");
        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();
        }

       int[] prefSum =  PrefixSum(arr);

        System.out.println("No. of Queries : ");
        int q = sc.nextInt();

        while (q-- >0){
            System.out.println("Enter Range: ");
            int l = sc.nextInt();
            int r = sc.nextInt();

            int ans = prefSum[r] - prefSum[l-1];

            System.out.println("SUM " +ans);
        }
    }
}
