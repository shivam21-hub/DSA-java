package Array;

import java.util.Scanner;

public class SquareOfNUmber {
    static void PrintArray(int[] arr){
        int n = arr.length;
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();
    }
    static int[] SortSquare(int []arr){
        int n = arr.length;
        int left =0 , right = n-1;
        int[] ans = new int[n];
        int k = n-1;
        while (left <= right){
            if(Math.abs(arr[left]) > Math.abs(arr[right])){
                ans[k--] = arr[left] * arr[left];
                left++;
            }
            else {
                ans[k--] = arr[right] * arr[right];
                right--;
            }
        }
        return ans;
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
        int[] ans = SortSquare(arr);
        System.out.println("Sorted Array");
        PrintArray(ans);
    }
}
