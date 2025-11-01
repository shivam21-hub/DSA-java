package SORTING;

import java.util.Scanner;

public class INSERTIONSORT {
    static void Insertionsort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int j = i;
            while(j > 0 && arr[j] < arr[j-1]){
                // SWAP
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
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
        Insertionsort(arr);
        for (int i :arr){
            System.out.print(i+" ");
        }
    }
}

