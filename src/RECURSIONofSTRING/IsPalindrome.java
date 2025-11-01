package RECURSIONofSTRING;

import java.util.Scanner;

public class IsPalindrome {

    static boolean IsPalindrome(String s , int l , int r){
        if(l >= r) return true;
        return (s.charAt(l) == s.charAt(r) && IsPalindrome(s , l+1 , r-1));
        }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int l = 0;
        int r = s.length() -1;
        System.out.println(IsPalindrome(s , l ,r));
    }
}
