package BINARYSEARCH;

public class DistributionCHOCOLATE {
    static boolean IsDivisionPossible(int[] arr, int m, int maxChocoAllowed){
        int numofStudents = 1;
        int choco = 0;
        for (int i= 0;i < arr.length; i++){
            if (arr[i] > maxChocoAllowed) return false;
            if (choco + arr[i] <= maxChocoAllowed){
                choco += arr[i];
            }
            else {
                numofStudents++;
                choco = arr[i];
            }
        }
        if (numofStudents > m) return false;
        else {
            return true;
        }
    }

    static int Distribution(int[] arr , int m){
        if(arr.length < m) return -1;
        int ans = 0, st = 1, end = (int)1e9;

        while (st <= end){
            int mid = st +(end - st)/2;
            if(IsDivisionPossible(arr,m,mid)){
                ans  = mid;
                end = mid - 1;
            }
            else {
                st = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {12,34,77,90};
        int m = 3;
        System.out.println(Distribution(arr, m));
    }
}
