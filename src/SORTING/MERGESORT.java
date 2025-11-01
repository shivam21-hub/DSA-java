package SORTING;

import java.util.Scanner;

public class MERGESORT {
    static void DisplayArray(int[] arr){
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    static void Merge(int[] arr , int l , int mid , int r){
        int n1 = mid - l + 1, n2 = r - mid;
        int[] left = new int[n1];
        int[] right = new int[n2];
        int i, j, k ;
        for(i=0;i<n1;i++) left[i] = arr[l+i];
        for (j=0;j<n2;j++) right[j] = arr[mid+1+j];
        i = 0;
        j = 0;
        k = l;
        while (i< n1 && j< n2) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }
            while (i < n1){
                arr[k++] = left[i++];
            }
            while (j< n2){
                arr[k++] = right[j++];
            }
    }

    static void MergeSort(int[] arr,int l , int r){
        if (l >= r){
            return;
        }
        int mid = (l+r)/2;
        MergeSort(arr , l , mid);
        MergeSort(arr , mid+1 , r);
        Merge(arr, l , mid , r);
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
        MergeSort(arr,0, n-1);
        System.out.println("After Sorting");
        DisplayArray(arr);
    }
}
