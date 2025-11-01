package RECURSION;

import java.util.Scanner;

public class Print1toN {
    static void primt(int n){
        if(n == 1){
            System.out.println(1);
            return ;
        }
        else {
             primt(n-1);
        }
        System.out.println(n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        primt(n);
    }
}
