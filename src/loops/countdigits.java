package loops;
import java.util.Scanner;
public class countdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int count = 0;
        while (n!=0){
            n = n/10;
            count++;
        }
        System.out.println("The no. of digits: "+count);
    }
}
