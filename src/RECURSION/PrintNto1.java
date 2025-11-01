package RECURSION;

import java.util.Scanner;

public class PrintNto1 {
    static void PrintDec(int n){
        // BASE WORK

        if(n==1)
        {
            System.out.println(1);
            return;
        }

        // SELF WORK
        System.out.println(n);

        // RECURSIVE RELATION
        PrintDec(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        PrintDec(n);
    }
}
