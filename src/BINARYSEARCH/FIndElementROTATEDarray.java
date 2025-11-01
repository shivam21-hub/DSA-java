package BINARYSEARCH;

public class FIndElementROTATEDarray {
    static int FindELement(int[] arr, int target){
        int n = arr.length;
        int st = 0, end = n-1;
        int ans  = -1;
        while (st <= end){
            int mid = st + (end - st)/2;
            if(arr[mid] == target){
                return mid;
            }
            if(arr[mid] < arr[end]){ // MID TO END IS SORTED
                if(target > arr[mid] && target <= arr[end])
                    st = mid + 1;
                else
                    end  = mid - 1;
            }
           else { // START TO MID IS SORTED
                if (target >= arr[st] && target < arr[mid]) {
                    end = mid - 1;
                }
                else st = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println(FindELement(arr , target));
    }
}
