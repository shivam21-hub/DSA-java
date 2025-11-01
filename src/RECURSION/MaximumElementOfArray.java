package RECURSION;

import java.util.Scanner;

public class MaximumElementOfArray {
    static int Maximum(int[] arr , int idx){
        // BASE CASE
        if(idx == arr.length-1) return arr[idx];

        // RECURSIVE WORK
       int SmallAns =  Maximum(arr, idx+1);

       // SELF WORK
        return Math.max(arr[idx] ,SmallAns);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 16, 9, 100, 8};
        int idx = 0;
        System.out.println(Maximum(arr, idx));
    }
}
