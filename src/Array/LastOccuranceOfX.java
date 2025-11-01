package Array;

import java.util.Scanner;

public class LastOccuranceOfX {
    public static int lastOccurnce(int arr[] , int x){
        int lastindex = -1;
        for(int i=0;i< arr.length;i++){
            if(arr[i]==x){
                lastindex = i;
            }
        }
        return lastindex;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]= {1,2,4,1,5,1,6,1};
        System.out.println("Enter targeted Element: ");
        int x = sc.nextInt();
        System.out.println("LAST OCCURANCE OF X: "+lastOccurnce(arr , x));
    }
}
