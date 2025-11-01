package BINARYSEARCH;

public class RACETRACK {
    static boolean ISPossible(int[] arr , int k , int distance){
        int kidPlaced = 1;
        int Lastkid = arr[0];
        for(int i = 0; i< arr.length;i++){
            if ((arr[i] - Lastkid) >= distance){
                kidPlaced++;
                Lastkid = arr[i];
            }
        }
       return kidPlaced >= k;
    }

    static int Racetrack(int[] arr , int k){
        if(k > arr.length) return -1;
        int st = 0, end = (int)1e9;
        int ans = -1;
        while (st <= end){
            int mid = st + (end - st)/2;
            if(ISPossible(arr,k,mid)){
                ans = mid;
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,4,8,9};
        int kids = 3;
        System.out.println(Racetrack(arr,kids));
    }
}
