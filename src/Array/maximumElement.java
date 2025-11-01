package Array;

import java.util.Scanner;

public class maximumElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size :");
        int n = sc.nextInt();
        int arr[] = new int[n];
        // maximum element
        int max = arr[0];
        System.out.println("Enter elements of array: ");
        for(int i=0;i< arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0;i< arr.length;i++){
            if(arr[i] >max){
                max = arr[i];
            }
        }
        // second largest element
        int Smax = arr[0];
        for(int i=0;i< arr.length;i++){
            if(arr[i] > Smax && arr[i]!= max){
                Smax = arr[i];
            }
        }
        System.out.println("The max element is "+max);
        System.out.println("The second max element is "+Smax);
    }
}
