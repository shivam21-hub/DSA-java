package RECURSION;

import java.util.Scanner;

public class GCD {
    // USING LOOP
    static int GCD(int x , int y){
        while (x%y != 0){
            int rem = x%y;
            x = y;
            y = rem;
        }
        return y;
    }

    // USING RECURSION
    static int gcd(int x , int y){
        if(y == 0 ) return x;
        return gcd(y , x%y);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int ans = GCD(a , b);
        int hcf = gcd(a , b);
        System.out.println("The GCD using LOOP " +ans);
        System.out.println("The GCD using RECURSION "+ hcf);
    }
}
