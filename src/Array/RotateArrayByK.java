package Array;

import java.util.Arrays;
import java.util.Scanner;
 // Using Extra Array
public class RotateArrayByK {
     static int[] rotate(int[] arr, int k){
        int n = arr.length;
        k = k % n;
        int[] ans = new int[n];
        int j = 0;
        for(int i = n-k; i < n; i++){
            ans[j++] = arr[i];
        }
        for(int i=0; i<n-k ; i++){
            ans[j++] = arr[i];
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array:");
        int n = sc .nextInt();
        int[] arr = new int[n];
        System.out.println("Enter no. of steps: ");
        int k= sc.nextInt();
        System.out.println("Enter elements of Array:");
        for(int i=0;i< arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Original Array: ");
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();
        int[] ans = rotate(arr , k);
        System.out.print("The Rotated Array is : ");
        System.out.println(Arrays.toString(ans));
    }
}
