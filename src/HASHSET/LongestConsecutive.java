package HASHSET;

import java.util.HashSet;

public class LongestConsecutive {

    public static int LongestSequence(int[] arr){
        HashSet<Integer> st = new HashSet<>();
        for (int num : arr) st.add(num);
        int maxLength = 0;
        for (int num : st){
            if(!st.contains(num-1)){ // num is starting point of a sequence
                int cuurNum = num;
                int currLength = 1;
                while (st.contains(cuurNum+1)){
                    currLength++;
                    cuurNum++;
                }
                maxLength = Math.max(maxLength,currLength);
            }
        }
        return maxLength;
    }
    public static void main(String[] args) {


    }
}
