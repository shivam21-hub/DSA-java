package BINARYSEARCH;

public class FirstOccurence {
    static int FirstOccurence(int[] arr, int target){
        int n = arr.length;
        int st =0;
        int end = n-1;
        int fo =-1;
        while (st <= end){
            int mid = st + (end - st)/2;
            if(target == arr[mid]){
                fo = mid;
                end = mid -1;
            } else if (target < arr[mid]) {
                end = mid - 1;
            }
            else st = mid + 1;
        }
        return fo;
    }
    public static void main(String[] args) {
        int[] arr = {2,2,5,5,6,6,8,9,9,9};
        int target = 9;
        int ans = FirstOccurence(arr, target);
        System.out.println(ans);
    }
}
