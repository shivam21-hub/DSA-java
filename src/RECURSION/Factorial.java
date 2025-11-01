package RECURSION;

import java.util.Scanner;

public class Factorial {
    static int Factorial(int n) {
        if (n == 0) {
            return 1;
        }
//        int ans = Factorial(n-1) * n;
//        return ans;
        return n* Factorial(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
       int fact =  Factorial(n);
        System.out.println(fact);
    }
}
