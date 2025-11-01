package SORTING;

import java.util.Scanner;

public class BUBBLESORT {

    static void Bubblesort(int[] arr){
        int n = arr.length;

        // n-1 iterations
        for(int i=0;i<n-1;i++){
            boolean flag = false;
            for(int j =0;j<n-i-1;j++){
                // last i elements are already sorted
                if(arr[j] > arr[j+1]){
                    // SWAP a[j] and a[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = true;
                }
            }
            if(!flag){
                return;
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
        Bubblesort(arr);
        for (int i :arr){
            System.out.print(i+" ");
        }
    }
}
