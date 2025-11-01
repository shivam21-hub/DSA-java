package conditionals;
import java.util.Scanner;
public class Divisibleby3and5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the integer:");
        int n = sc.nextInt();
        if(n%5==0 && n%3!=0){
            System.out.println("Integer is divisible by 5 but not by 3");
        }
        else{
            System.out.println(" divisible by 3");
        }
    }
}
