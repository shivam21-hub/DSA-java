package RECURSIONofSTRING;

import java.util.Scanner;

public class REVERSEstring {
    static String ReverseString(String s , int idx){
        if(idx == s.length()) return "";
        return ReverseString(s , idx+1) + s.charAt(idx);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int idx = 0;
        String p = ReverseString(s , idx);
        System.out.println(p);
    }
}
