package STRINGS;

import java.util.Scanner;

public class Palindrome {
    public static boolean isPalindrome(String s){
        int i =0 , j = s.length()-1;
        while(i < j){
            if (s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
       return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "level";
        int count = 0;
        for(int i =0;i<str.length();i++){
            for (int j =i+1;j<=str.length();j++){
                if(isPalindrome(str.substring(i,j)) == true){
                    System.out.print(str.substring(i,j)+" ");
                    count++;
                }
            }
        }
        System.out.println("\nThe no. of Palindrome is "+count);
//        StringBuilder gtr = new StringBuilder(str);
//        gtr.reverse();
//        String s = gtr + "";
//        if(str.equals(s)){
//            System.out.println("Palindrome");
//        }
//        else {
//            System.out.println("Not Palindrome");
//        }

//        int i =0 , j = str.length()-1;
//        while(i < j){
//            if (str.charAt(i) != str.charAt(j)){
//                System.out.println("Not Palindrome");
//                break;
//            }
//            i++;
//            j--;
//        }
//        System.out.println("Palinrome");
    }
}
