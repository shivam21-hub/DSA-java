package methods;
import java.util.Scanner;
public class PnC {
    public static int factorial(int n){
        int fact = 1;
        for(int i=1 ; i<=n;i++){
            fact *=i;
        }
        return fact;
    }
    public static int combination(int n , int r){
        int res;
        if(n>=r) {
            res = factorial(n) / (factorial(r) * factorial(n - r));
            return res;
        }
        return 0;
    }
    public static int permutation(int n , int r){
        int ans;
        ans = factorial(n)/(factorial(n-r));
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Enter r: ");
        int r = sc.nextInt();
        combination(n,r);
        permutation(n,r);
        System.out.println("The combination of "+n+" and "+r+" is "+combination(n,r));
        System.out.println("The permutation of "+n+" and "+r+" is "+permutation(n,r));
    }
}
