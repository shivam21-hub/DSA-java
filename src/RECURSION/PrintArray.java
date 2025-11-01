package RECURSION;

import java.util.Scanner;

public class PrintArray {
    static void PrintArray(int[] arr , int idx){
        if( idx == arr.length)return;
        System.out.print(arr[idx]+" ");
        PrintArray(arr , idx+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 5, 4, 3, 2, 1};
        int idx = 0;
        PrintArray(arr , idx);
    }
}
