package Array;

import java.util.Scanner;

public class RepeatedValue {
    public static int FirstREpeated(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]){
                    return arr[i];
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int ans = 0;
        System.out.println("Enter elements of Array:");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("The First Repeated Element is: "+FirstREpeated(arr));
    }
}
