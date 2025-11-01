package RECURSION;

import java.util.Scanner;

public class SUMARRAY {
    static int SUM(int[] arr , int idx) {
        // BASE CASE ALTENATIVE if(idx == arr.length -1) return arr[idx]
        if(idx == arr.length) return 0;

        int SmallSum = SUM(arr , idx+1);

        return arr[idx] + SmallSum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 6, 9, 10, 22};
        int idx = 0;
        System.out.println(SUM(arr, idx));
    }
}
