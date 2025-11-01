package RECURSION;

import java.util.Scanner;

public class Power {
    // time and space complexity is O(q)

    static int pow(int p , int q){
        if(q == 1) {
            return p;
        }
        return p *pow( p , q-1);
    }

    // time complexity is O(log q)

    static int power(int p , int q) {
        if (q == 0) return 1;
        int smallPow = power(p , q/2);
        if (q % 2 == 0) {
            return smallPow * smallPow ;
        }
            return p* smallPow * smallPow ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER BASE");
        int p = sc.nextInt();
        System.out.println("ENTER POWER");
        int q = sc.nextInt();
       // int power = pow(p,q);
        int pow = power(p,q);
        System.out.println("The "+p+" to Power "+q+" is "+ pow);
    }
}
