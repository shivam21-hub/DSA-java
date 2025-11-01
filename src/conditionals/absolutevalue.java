package conditionals;
import java.util.Scanner;
public class absolutevalue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the interger");
        int n = sc.nextInt();
        if(n<0){
            System.out.println("The absolute value is: "+ -n);
        }
        else {
            System.out.println("the absolute value is:"+n);
        }
    }
}
