package BINARYSEARCH;

public class BinarysearchALGO {

    // USING RECURSION
    static boolean Search(int[] arr, int st, int end, int target){
        // BASE CASE
        if(st > end) return false;
        int mid = st + (end - st)/2;
        if(target == arr[mid]) return true;
        else if (target < arr[mid]) {
            // SUB PROBLEM
            return  Search(arr , st, mid-1, target);
        }
        // SUB PROBLEM
        else return Search(arr, mid+1, end, target);
    }

    // USING LOOP
    static boolean BinarySearch(int[] arr, int target){
        int n = arr.length;
        int st = 0, end = n-1;

        while (st <= end){
            int mid = st + (end - st)/2;
            if(arr[mid] == target) return true;
            else if (target < arr[mid]){
                end = mid -1;
            }
            else{
                st = mid + 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,5,8,9,45};
        int target = 0;
        while (target != 10) {
            System.out.printf("%d exists in array %b \n ",target, BinarySearch(arr, target));
            System.out.printf("%d exists in array %b \n ",target, Search(arr,0, arr.length, target));
            System.out.println();
            target++;
        }
    }
}
