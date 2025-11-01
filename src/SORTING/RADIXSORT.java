package SORTING;

import java.util.Scanner;

public class RADIXSORT {
    static void DisplayArray(int[] arr){
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    static int FindMax(int[] arr){
        int mx = arr[0];
        for(int i =0;i< arr.length;i++){
            if(arr[i] > mx){
                mx = arr[i];
            }
        }
        return mx;
    }


    static void CountSort(int[] arr, int place ){
        int n = arr.length;
        int[]  output = new int[n];
        int max = FindMax(arr);
        int[] count = new int[10];
        for (int i=0;i<arr.length;i++){
            count[(arr[i]/place)%10] ++;
        }
        // make prefix sum array of count array
        for(int i=1;i< count.length;i++){
            count[i] += count[i-1];
        }

        for (int i=n-1;i>=0;i--){
            int idx = count[(arr[i]/place)%10] - 1;
            output[idx] = arr[i];
            count[(arr[i]/place)%10]--;
        }

        // copy all elements of output to array
        for(int i =0;i<n;i++){
            arr[i] = output[i];
        }
    }

    static void RadixSort(int[] arr){
        int max = FindMax(arr);
        for (int place = 1;max/place > 0; place*=10){
            CountSort(arr , place);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Elements ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Array before sorting");
        DisplayArray(arr);
        RadixSort(arr);
        System.out.println("After Sorting");
        DisplayArray(arr);
    }
}
