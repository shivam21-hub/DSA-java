package conditionals;
import java.util.Scanner;
public class profitloss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("the cost price:");
        double n = sc.nextDouble();
        System.out.println("enter selling price:");
        double m = sc.nextDouble();
        if(m>n){
            System.out.println("seller made profit and profit is equal to: "+(m-n));
        }
        else {
            System.out.println("seller made loss and loss is equal to :"+(n-m));
        }
    }
}
