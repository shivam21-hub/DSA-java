package RECURSION;

import java.util.Scanner;

public class SumofDigits {
    static int SumofDigits(int n){
        if(n >= 0 && n<= 9){
            return n;
        }
        return SumofDigits(n/10) + n%10;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int sum = SumofDigits(n);
        System.out.println("The sum of Digits is "+ sum);
    }
}
// Time complexity is O(d) and space complexity is O(d) where d is no. of digits
