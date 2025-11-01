package loops;
import java.util.Scanner;
public class breakloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i < n; i++) {
            if(i%3 == 0) {
                continue;
            }
            System.out.println(i);
        }
    }
}
