package RECURSIONofSTRING;

import java.util.Scanner;

public class FROGproblem {

    static int Bestcase(int[] h , int n , int idx){
        // BASE CASE
        if(idx == n-1) return 0;
        int opt1 = Math.abs(h[idx] - h[idx+1]) + Bestcase(h , n, idx+1);

        if(idx == n-2) return opt1;
        int opt2 = Math.abs(h[idx] - h[idx+2])+ Bestcase(h, n, idx+2);
        return Math.min(opt1 , opt2);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Bestcase(arr , arr.length, 0));
    }
}
