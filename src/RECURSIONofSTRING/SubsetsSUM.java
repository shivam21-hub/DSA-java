package RECURSIONofSTRING;

import java.util.Scanner;

public class SubsetsSUM {

    static void subsetsSUM(int[] a , int n , int idx ,int currSum){
        // BASE CASE
        if(idx >= n) {
            System.out.println(currSum);
            return;
        }

        // curr idx + currSum
        subsetsSUM(a, n, idx+1, currSum+a[idx]);

        // curr ans
        subsetsSUM(a, n, idx+1, currSum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {2,4,5};
        subsetsSUM(arr , arr.length, 0, 0);
    }
}
