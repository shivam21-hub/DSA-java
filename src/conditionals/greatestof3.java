package conditionals;
import java.util.Scanner;
public class greatestof3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 1st number:");
        int a = sc.nextInt();
        System.out.println("enter 2nd number:");
        int b = sc.nextInt();
        System.out.println("enter 3rd number:");
        int c = sc.nextInt();
//        if(a>b && a>c){
//            System.out.println(a+" is greatest");
//        }
//        else if(b>a && b>c){
//            System.out.println(b+" is greatest");
//        }
//        else{
//            System.out.println(c+" is greatest");
//        }
        if(a>b){
            if(a>c){
                System.out.println(a+" is largest");
            }
            else{
                System.out.println(c+" is largest"); // b < a < c
            }
        }
        else { // a < b
            if(b>c){
                System.out.println(b+" is largest");
            }
            else{
                System.out.println(c+" is largest"); // b < c
            }
        }
    }
}
