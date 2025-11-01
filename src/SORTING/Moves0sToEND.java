package SORTING;

import java.util.Scanner;

class Moves0sToEND {
    public static void Moves0s(int[] arr){
        int n = arr.length;
        boolean flag = false;
        for (int i = 0; i<n-1; i++){
            for(int j = 0 ;j<n-i-1;j++){
                if(arr[j] == 0 && arr[j+1] !=0){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = true;
                }
            }
            if(!flag) {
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
        Moves0s(arr);
        for (int i :arr){
            System.out.print(i+" ");
        }
    }
}