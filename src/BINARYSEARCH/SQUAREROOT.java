package BINARYSEARCH;

import java.util.Scanner;

public class SQUAREROOT {
    static int Squareroot(int x){
        int st = 0, end = x;
        int ans = -1;
        while(st <= end){
            int mid = st + (end - st)/2;
          int value = mid * mid ;
          if(x == value) return mid;
          else if (value > x) {
              end = mid -1;
          }
          else {
              st = mid + 1;
              ans = mid;
          }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println("The Square root of "+x+" is "+ Squareroot(x));
    }
}
