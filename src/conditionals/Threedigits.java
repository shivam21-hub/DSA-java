package conditionals;
import java.util.Scanner;
public class Threedigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        if(n>99 && n<=999){
            System.out.println("the number you entered is 3 digits number");
        }
        else{
            System.out.println("not 3 digits");
        }
    }
}
