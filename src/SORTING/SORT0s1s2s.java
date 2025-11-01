package SORTING;

public class SORT0s1s2s {
    static void DisplayArray(int[] arr){
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    static void Swap(int[] arr, int x , int y){
        int temp= arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    static void Sort0s1s2s(int[] arr){
        int low =0, mid = 0, hi = arr.length-1;
        while (mid <= hi){
            if(arr[mid] == 0){
                Swap(arr, mid, low);
                    low++;
                    mid++;
                }
            else if(arr[mid] == 1){
                mid++;
            }
           else {
               Swap(arr, mid , hi);
               hi--;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {2, 1, 1, 2, 2, 0, 0, 1, 1, 2, 2, 0, 1};
        Sort0s1s2s(arr);
        DisplayArray(arr);
    }
}
