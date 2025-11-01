package RECURSIONofSTRING;

import java.util.Scanner;

public class Palindrome {
    //  USING REVERSE STRING
    static String Palindrome(String s , int idx){
        if(idx == s.length()) return "";
        return Palindrome(s , idx+1) + s.charAt(idx);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int idx = 0;
        String rev = Palindrome(s , idx);

        if(rev.equals(s)){
            System.out.printf("%s is PALINDROME", s);
        }
        else {
            System.out.printf("%s is  NOT PALINDROME", s);
        }
    }
}
