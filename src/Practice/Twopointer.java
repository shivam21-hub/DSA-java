package Practice;

import java.util.Scanner;

public class Twopointer {
    static void PrintArray(int[] arr){
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static void swap(int[] arr , int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void EvenOddSort(int[] arr){
        int n = arr.length;
        int left =0, right = n-1;
        while(left < right){
            if(arr[left]%2 == 1 && arr[right]%2== 0){
                swap(arr , left , right);
                left++;
                right--;
            }
            if(arr[left]%2 == 0){
                left++;
            }
            if(arr[right]%2 ==1){
                right--;
            }
        }
    }
    static int[] PrifixSum(int[]  arr){
        for(int i =1;i<arr.length;i++){
            arr[i] += arr[i-1];
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size of Array: ");
        int n = sc.nextInt();
        int[] arr = new int[n+1];
        System.out.println("Enter the Elements: ");

        for(int i=1;i<= arr.length;i++){
            arr[i] = sc.nextInt();
        }
//        System.out.println("ORIGINAL ARRAY:");
//        PrintArray(arr);
      //  EvenOddSort(arr);
        int[] PrefSum = PrifixSum(arr);
      // System.out.println("SORTED ARRAY:");
       // PrintArray(arr);
        System.out.println("Enter no. of Quries:");
        int q = sc.nextInt();

        while(q-- >0){
            System.out.println("Enter Range:");
            int l = sc.nextInt();
            int r = sc.nextInt();

            int ans = PrefSum[r] - PrefSum[l-1] ;
            System.out.println(ans);
        }
    }
}
