package conditionals;
import java.util.Scanner;
public class rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length :");
        int l = sc.nextInt();
        System.out.println("Enter the breadth :");
        int b = sc.nextInt();
        int area = l*b;
        int perimeter = 2*(l+b);
        if(area > perimeter){
            System.out.println("Area is greater than perimeter");
        }
        else if(area==perimeter){
            System.out.println("Area is equal to perimeter");
        }
        else{
            System.out.println("perimeter is greater than area");
        }
    }
}
