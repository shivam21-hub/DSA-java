package Array;

import java.util.Scanner;

public class marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array :");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter marks of students: ");
        for(int i=0;i<= arr.length;i++){
             arr[i] = sc.nextInt();
            if(arr[i] <= 35){
                System.out.println("The index of that student is scored less than 35: "+i);
            }
        }
    }
}
