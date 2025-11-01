package loops;
import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int fact = 1;
        for(int i=0;i<=n;i++){
            if(i==0){
                i = 1;
            }
            fact *=i;
            System.out.println("The factorial of " +i+ " = "+fact);
        }
        System.out.println("the factorial of " + n + " : "  +  fact);
    }
}
