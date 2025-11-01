package RECURSION.SumofNaturalNo;

import java.util.Scanner;

public class withAlternateSign {
    static int Sum(int n){
        if(n == 0) return 0;
        if(n%2 == 0)
            return Sum(n-1) - n;
        else
            return Sum(n-1) + n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = Sum(n);
        System.out.println(ans);
    }
}
