package patternprinting;
import java.util.Scanner;
public class rectangular {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // this is we have to print
        /* *******
           *******
           *******
         */
        System.out.println("Enter row: ");
        int r = sc.nextInt();
        System.out.println("Enter column: ");
        int c = sc.nextInt();
//        for(int i=1;i<=r;i++){
//            for(int j =1 ;j<=c;j++){
//                System.out.print("*");
//            }
//            System.out.println(); // new line
//        }
        /* *******
           *     *
           *     *
           *******
         */
        for(int i = 1;i<=r;i++){
            for(int j=1;j<=c;j++){
                if(i==1 || i==r || j==1 || j==c){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
