package Array;
import java.util.Arrays;
import java.util.Scanner;

public class RotateByKM2 {
    static void reverse(int []arr , int i , int j){
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j]  = temp;
            i++;
            j--;
        }
    }
    static void Rotateinplace(int []arr , int k){
        int n = arr.length;
        k = k % n;

        reverse(arr , 0 , n-k-1);
        reverse(arr , n-k , n-1);
        reverse(arr , 0 , n-1);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter no. of steps: ");
        int k = sc.nextInt();
        System.out.println("Enter elements of Array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Original Array: ");
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();
         Rotateinplace(arr , k);
        System.out.println("The rotated array is: " + Arrays.toString(arr));
    }
}
