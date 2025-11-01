package SORTING;

import java.util.Scanner;

public class COUNTSORT {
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

    static void BasicCountSort(int[] arr ){
        int max = FindMax(arr);
        int[] count = new int[max+1];
        for (int i=0;i<arr.length;i++){
            count[arr[i]] ++;
        }
        int k = 0;
        for (int i=0;i< count.length;i++){
            for (int  j=0;j<count[i];j++){
                arr[k++] = i;
            }
        }
    }

    static void CountSort(int[] arr ){
        int n = arr.length;
        int[]  output = new int[n];
        int max = FindMax(arr);
        int[] count = new int[max+1];
        for (int i=0;i<arr.length;i++){
            count[arr[i]] ++;
        }
        // make prefix sum array of count array
        for(int i=1;i< count.length;i++){
            count[i] += count[i-1];
        }

        // find the index of each element in original array and put it in output array
        for (int i=n-1;i>=0;i--){
            int idx = count[arr[i]] - 1;
            output[idx] = arr[i];
            count[arr[i]]--;
        }

        // copy all elements of output to array
        for(int i =0;i<n;i++){
            arr[i] = output[i];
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
        CountSort(arr);
        System.out.println("After Sorting");
        DisplayArray(arr);
    }
}

