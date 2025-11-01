package conditionals;
import java.util.Scanner;
public class Divisibleby3N5butnotby15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the integer:");
        int n = sc.nextInt();
//        if(n%5==0 || n%3==0 ) {
//            if (n%15!=0) {
//                System.out.println("Integer is divisible by 5 and 3 but not by 15");
//            }
//            else{
//                System.out.println(" not valid ");
//        }
//        }
//        else{
//            System.out.println("not valid");
//        }
        if((n%5==0 || n%3==0) && n%15!=0){
            System.out.println("Integer is divisible by 5 and 3 but not by 15");
        }
        else{
            System.out.println("invalid ");
        }
    }
}
