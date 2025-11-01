package patternprinting;
import java.util.Scanner;
public class triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter n:");
//        int n = sc.nextInt();
        /*  *
            **
            ***
            ****
         */
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print(" * ");
//            }
//            System.out.println();
//        }
        /* *****
           ****
           ***
           **
           *
         */
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=n-(i-1);j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        /*         *
                 * * *
               * * * * *
             * * * * * * *
         */
        System.out.println("Enter no. of rows:");
        int r = sc.nextInt();
        for(int i=1;i<=r;i++){
            for(int j=1;j<=r-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=2*i-1; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
