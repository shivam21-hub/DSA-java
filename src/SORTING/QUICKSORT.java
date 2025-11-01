package SORTING;

import java.util.Scanner;

public class QUICKSORT {
    static void DisplayArray(int[] arr){
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    static void Swap(int[] arr , int x , int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }


    static int partiition(int[] arr,int st,int end){
        // to put pivot element at its right position
        int pivot = arr[st];
        int eleLessThan_pivot = 0;
        for (int i = st+1;i<=end;i++){
            if(arr[i] <= pivot) eleLessThan_pivot++;
        }
        int pivot_index = st + eleLessThan_pivot;
        Swap(arr , st, pivot_index);

        // to fill elements before and after pivot
        int i = st, j = end;
        while(i < pivot_index && j > pivot_index){
            while (arr[i] <= pivot) i++;
            while(arr[j] > pivot) j--;
            if(i < pivot_index && j > pivot_index){
                Swap(arr , i , j);
                i++;
                j--;
            }
        }
        return pivot_index;
    }

    static void QuickSort(int[] arr, int st, int end ){
        if(st >= end) return;

        int pi = partiition(arr, st, end);
        QuickSort(arr, st, pi-1);
        QuickSort(arr, pi+1 , end);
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
        QuickSort(arr,0, n-1);
        System.out.println("After Sorting");
        DisplayArray(arr);
    }
}

