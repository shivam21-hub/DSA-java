package conditionals;
import java.util.Scanner;
public class straightline {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       double x1 = 2, x2= 3, x3= 4, y1 = 2 , y2 = 3, y3 = 5;
       if((y2-y1)/(x2-x1) == (y3-y2)/(x3-x2)){
           System.out.println("all points lie on straight line");
       }
       else{
           System.out.println("not lies on straight line");
       }
    }
}
