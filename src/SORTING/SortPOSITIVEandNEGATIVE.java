package SORTING;

public class SortPOSITIVEandNEGATIVE {
    static void DisplayArray(int[] arr){
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }


    static void partition(int[] arr) {
        int l = 0, r = arr.length-1;
        while (l < r) {
            while (arr[l] < 0) l++;
            while (arr[r] >= 0) r--;
            if (l < r) {
                int temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;
                l++;
                r--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {-13, 20, 7, 8, -4, -13, 11, -5, -13};
        partition(arr);
        DisplayArray(arr);
    }
}
