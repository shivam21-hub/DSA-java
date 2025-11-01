package Array;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // with using extra array
//        int arr[] ={1,2,3,4,5,6};
//        int brr[] = new int[6];
//        for(int i=0;i< arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
//        System.out.println();
//        for(int i=0;i< arr.length;i++){
//            brr[i] = arr[5- i];
//            System.out.print(brr[i]+" ");
//        }


        // WITHOUT USING EXTRA ARRAY
        System.out.println("Enter size of Array:");
        int n = sc .nextInt();
        int arr[] = new int[n];
        System.out.println("Enter elements of Array:");
        for(int i=0;i< arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int i = 0;
        int j = n-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
