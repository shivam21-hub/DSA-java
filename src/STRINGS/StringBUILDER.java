package STRINGS;

import java.util.Scanner;

public class StringBUILDER {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        StringBuilder str = new StringBuilder("Hello");
//        str.append(" wolrd");
//        System.out.println(str);
//        str.setCharAt(0,'P');
//        System.out.println(str);
//        str.insert(1,'O');
//        System.out.println(str);
//        str.reverse();
//        System.out.println(str);
        str.delete(1,3);
        System.out.println(str);
    }
}
