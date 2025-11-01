package Array;

import java.util.Scanner;

public class PrefixANDsuffixSUMEQUAL {
    static int Findtotalsum(int[] arr){
        int TotalSum = 0;
        for(int i =0;i< arr.length;i++){
            TotalSum += arr[i];
        }
        return TotalSum;
    }

    static boolean EqualSumPartition(int[] arr){
        int totalsum = Findtotalsum(arr);
        int PrefixSum = 0;
        for(int i=0;i< arr.length;i++){
            PrefixSum += arr[i];
            int SuffixSum = totalsum - PrefixSum;
            if(SuffixSum == PrefixSum){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements of Array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Equal Partition Possible: "+EqualSumPartition(arr));
    }
}
