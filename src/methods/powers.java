package methods;
import java.util.Scanner;
public class powers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter base: ");
        int a = sc.nextInt();
        System.out.println("Enter power:");
        int b = sc.nextInt();
        int c = sc.nextInt();
//        int ans = 1;
//        for(int i = 0;i<b;i++){
//            ans *=a;
//        }
//        System.out.println("the result is : "+ans);
        System.out.println(Math.pow(a,b));
        System.out.println(Math.max(a,Math.max(b,c)));
        System.out.println(Math.min(a,Math.min(b,c)));
    }
}
