package BACKTRACKING;

import java.util.ArrayList;
import java.util.List;

public class Permutation {

    public static void printPer(String s , String t, List<String> ll){
        if(s.equals("")){
            ll.add(t);
            return;
        }
       for (int i =0;i<s.length();i++){
           char ch = s.charAt(i);
           String left = s.substring(0,i);
           String right = s.substring(i+1);
           String rem = left + right;
           printPer(rem,t+ch,ll);
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        List<String> ll = new ArrayList<>();
        printPer(str,"",ll);
        for (int i=0;i<ll.size();i++){
            System.out.println(ll.get(i));
        }
    }
}
