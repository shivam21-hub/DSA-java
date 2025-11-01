package Array;

import java.util.Scanner;

public class EvenOddSorting {
    static void PrintArray(int[] arr){
        int n = arr.length;
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();
    }
    static void swap(int []arr , int i , int j){
        int temp= arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void EvenOddSort(int []arr){
        int n = arr.length;
        int left =0 , right = n-1;
        while(left < right){
            if(arr[left] %2 ==1 && arr[right]%2 ==0){
                swap(arr , left , right);
                left++;
                right--;
            }
            if(arr[left] %2==0){
                left++;
            }
            if(arr[right]%2 ==1){
                right--;
            }
        }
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
        EvenOddSort(arr);
        System.out.println("The sorted array:");
       PrintArray(arr);
    }
}
