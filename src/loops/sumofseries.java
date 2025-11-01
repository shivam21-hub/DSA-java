package loops;
import java.util.Scanner;
public class sumofseries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int sum = 0;
        for(int i=1;i<=n;i++) {
            if (i % 2 == 0) {
                sum -= i;
            }
            else {
                sum += i;
            }
        }
        System.out.println("the sum of series is: "+ sum); // s= 1-2+3-4+5....n
    }
}
