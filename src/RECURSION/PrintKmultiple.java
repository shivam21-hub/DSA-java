package RECURSION;

import java.util.Scanner;

public class PrintKmultiple {
    static void Multiple(int n , int k){
        // BASE CASE
        if(k==0) return ;

        // RECURSIVE RELATION
        Multiple(n , k-1);

        // SELF WORK
        System.out.println(n * k);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        System.out.println("The multiple of "+n+" is ");
        Multiple(n , k);
    }
}
