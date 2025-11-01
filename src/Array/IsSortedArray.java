package Array;

import java.util.Scanner;

public class IsSortedArray {
     static boolean isSorted(int[] arr){
         boolean flag = true;
         for(int i=1;i< arr.length;i++){
             if(arr[i] < arr[i-1]){
                 flag = false;
                 break;
             }
         }
         return flag;
     }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array:");
        int n= sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements of Array:");
        for(int i=0;i< arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Is Sorted array: "+isSorted(arr));
    }
}
