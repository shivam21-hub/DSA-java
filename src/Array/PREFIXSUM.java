package Array;

import java.util.Scanner;

public class PREFIXSUM {
    static void PrintArray(int[] arr) {
        int n = arr.length;
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();
    }

    // USING EXTRA ARRAY
//    static  int[] PrefixSum(int[] arr){
//        int n = arr.length;
//        int[] pref = new int[n];
//        pref[0] = arr[0];
//        for(int i=1;i< arr.length;i++){
//            pref[i] = pref[i-1] + arr[i];
//        }
//        return pref;
//    }


    // WITHOUT USING EXTRA ARRAY
    static int[] PrefixSum(int[] arr){
        int n = arr.length;
        for(int i=1;i<n;i++){
            arr[i] = arr[i] + arr[i-1];
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements of Array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Original Array: ");
        PrintArray(arr);
       // int[] pref = PrefixSum(arr);
        int[] ans = PrefixSum(arr);
        System.out.println("The converted Array: ");
        // PrintArray(pref);
        PrintArray(arr);
    }
}