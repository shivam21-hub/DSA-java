package SORTING;

import java.util.Scanner;

public class SELECTIONSORT {
    static void Selectionsort(int[] arr){
        int n = arr.length;
        for (int i =0;i<n-1;i++) {
            int min_idx = i;
            for (int j = i + 1; j <= n - 1; j++) {
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }
            if (min_idx != i) {
                int temp = arr[i];
                arr[i] = arr[min_idx];
                arr[min_idx] = temp;
            }
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Elements ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("After Sorting");
        Selectionsort(arr);
        for (int i :arr){
            System.out.print(i+" ");
        }
    }
}

