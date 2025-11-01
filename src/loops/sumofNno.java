package loops;
import java.util.Scanner;
public class sumofNno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int sum= 0;
        //      int i = 1;
//        while (n>=i){
//            sum +=i;
//            i++;
//        }
//        System.out.println("the sum of n: "+sum);
//        for(int i=1;i<=n;i++){
//            sum +=i;
//        }
//        System.out.println("the sum of n: "+sum);
//
        int i=1;
        while(n!=-1){
            sum +=n;
            //i++;
            n = sc.nextInt();
        }
        System.out.println(sum);
    }
}
