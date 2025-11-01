package HASHMAP;

import java.util.Arrays;
import java.util.*;

public class TwoSum {
    public static int[] twoSum(int[] arr, int x){
        int n = arr.length;
        int[] ans = {-1};
        HashMap<Integer,Integer> mp = new HashMap<>();
        for (int i =0;i<n;i++){
            int partner = x - arr[i];
            if (mp.containsKey(partner)){
                ans = new int[]{i,mp.get(partner)};
                return ans;
            }
            mp.put(arr[i],i);
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {1,5,7,4};
        int target = 6;
        int[] ans = twoSum(arr,target);
        System.out.println(Arrays.toString(ans));
    }
}
