package RECURSION;

import java.util.ArrayList;
import java.util.Scanner;

public class FindIElementIdeces {

    //  RETURNN ARRAYLIST
    static ArrayList<Integer> AllIndices(int[]a , int x , int idx){
        ArrayList<Integer> ans = new ArrayList<>();
        // BASE CASE
        if(idx >= a.length) {
            return ans; // return empty array
        }

        // SELF WORK
        if(a[idx] == x){
            ans.add(idx);
        }
        // RECURSIVE WORK
       ArrayList<Integer> SmallAns =  AllIndices(a , x, idx+1);
        ans.addAll(SmallAns);
        return ans;
    }


    static void FindAllINDiCES(int[] a ,int x, int idx){
        if(idx >= a.length) return ;
        if(a[idx]== x){
            System.out.println(idx);
        }
       FindAllINDiCES(a, x , idx+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5,6,5,8,9,5,5};
        int idx = 0;
        int x = sc.nextInt();
      //  FindAllINDiCES(arr , x , idx);
        ArrayList<Integer> ans = AllIndices(arr , x , idx);
        for (Integer i : ans){
            System.out.println(i);
        }
    }
}
