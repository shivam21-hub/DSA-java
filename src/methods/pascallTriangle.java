package methods;

import java.util.Scanner;

public class pascallTriangle {
    public static int fact(int n) {
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows: ");
        int n = sc.nextInt();
        for (int i = 0; i <= n; i++) {
            for (int j = 1; j <= n - i; j++){
                System.out.print(" "+" ");
            }
                for (int j= 0; j <= i; j++) {
                    int iCj = fact(i) / (fact(i - j) * fact(j));
                    System.out.print(iCj + "   ");
                }
            System.out.println();
        }
    }
}
