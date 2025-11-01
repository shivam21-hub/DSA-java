package patternprinting;
import java.util.Scanner;
public class numericalpattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows:");
        int r = sc.nextInt();
        /* 1234567
           2345671
           3456712
           4567123
           5671234
           6712345
           7123456
         */
//        for(int i=1;i<=r;i++){
//            for(int j=i;j<=r;j++){
//                System.out.print(j );
//            }
//            for(int k=1;k<=i-1;k++){
//                System.out.print(k);
//            }
//            System.out.println();
//        }
        /*  1212
            2121
            1212
            2121
         */
//        for(int i=1;i<=r;i++){
//            for(int j=1 ;j<=r;j++){
//                if((i+j)%2==0){
//                    System.out.print("1");
//                }
//                else{
//                    System.out.print("2");
//                }
//            }
//            System.out.println();
//        }
        /* 1
           12
           123
           1234
         */
//        for(int i=1;i<=r;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print( j +" " );
//            }
//            System.out.println();
//        }
        /*     1
              121
             12321
            1234321
         */
        for(int i=1;i<=r;i++){
            for(int j=1;j<=r-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print(k);
            }
            for(int l=i-1 ; l>=1;l--){
                System.out.print(l);
            }
            System.out.println();
        }
    }
}
