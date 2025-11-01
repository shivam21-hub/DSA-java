package BINARYSEARCH;

public class MINinRotatedARRAY {
    static int MINELEMENT(int[] arr){
        int n = arr.length;
        int st = 0, end = n-1;
        int ans = -1;
        while(st <= end){
            int mid = st + (end - st)/2;
            if(arr[mid] > arr[n-1]){
                st = mid + 1;
            }
            else if (arr[mid] <= arr[n-1]){
                ans = mid;
                end = mid -1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {10,11,12,13,1,2,3,4,5,6,7,8,9};
        System.out.println(MINELEMENT(arr));
    }
}
