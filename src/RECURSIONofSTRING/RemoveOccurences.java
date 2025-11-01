package RECURSIONofSTRING;

import java.util.Scanner;

public class RemoveOccurences {

    static String OccurencesM2(String s){

        // BASE CASE
        if(s.length() == 0) return "";

        // RECURSIVE WORK
        String SmallAns = OccurencesM2(s.substring(1));
        char curreChar = s.charAt(0);

        // SELF WORK
        if(curreChar != 'a'){
            return curreChar + SmallAns;
        }
        else return SmallAns;

    }

    static String OccurencesM1(String s , int idx){
        // BASE CASE
        if(idx >= s.length()) return "";

        // RECURSIVE WORK
       String SmallAns = OccurencesM1(s , idx+1);
       char curreChar = s.charAt(idx);

       // SELF WORK
        if(curreChar != 'a'){
            return curreChar + SmallAns;
        }
        else return SmallAns;

}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int idx = 0;
        String p= OccurencesM1(s , idx);
        System.out.println(p);
        String q= OccurencesM2(s );
        System.out.println(q);
        }
    }
