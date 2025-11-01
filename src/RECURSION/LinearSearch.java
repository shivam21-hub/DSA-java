package RECURSION;

import java.util.Scanner;

public class LinearSearch {

    // RETURN INDEX OF ELEMENT
    static int Findindx(int[]arr , int x , int idx){
        if(idx >= arr.length) return -1;

        if(arr[idx] == x) return idx;

        return Findindx(arr , x, idx+1);
    }

    // RETURN TRUE FALSE TO FIND ELEMENT
    static boolean LinearSearch(int[] arr ,int x, int idx){
        if(idx >= arr.length) return false;

        if(arr[idx] == x) return true;

       return LinearSearch(arr , x, idx+1);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 16, 9, 100, 8};
        int idx = 0;
        System.out.println("Target");
        int x = sc.nextInt();
        System.out.println(Findindx(arr , x , idx));
//        if(LinearSearch(arr,x,idx)){
//            System.out.println("YES FOUND");
//        }
//        else {
//            System.out.println("NOT FOUND");
//        }
    }
}
