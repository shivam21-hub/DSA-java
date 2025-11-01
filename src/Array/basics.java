package Array;

import java.util.Scanner;

public class basics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // decleration and initialisation at same time
        int x[] = {12, 14, 21, 45, 56};
        // output of array
//        for(int i=0;i<x.length;i++){
//            System.out.println(x[i]);
//        }
//       int arr[] = new int[3];
//       arr[1] = 12;
//        System.out.println(arr[1]);
        System.out.println("Enter size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter elements:");
        // input
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        // output
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] +" ");
        }
    }
}
