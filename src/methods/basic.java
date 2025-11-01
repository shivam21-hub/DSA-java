package methods;
import java.util.Scanner;
class Algebra{
    int sum(int a , int b){
        int ans = a + b;
        return ans;
    }
}
public class basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number:");
        int a = sc.nextInt();
        System.out.println("Enter 2nd:");
        int b = sc.nextInt();
        Algebra obj = new Algebra();
        int ans = obj.sum(a,b);
        System.out.println("the sum of "+ a+ " and " +b+ " is : " +ans);
    }
}
