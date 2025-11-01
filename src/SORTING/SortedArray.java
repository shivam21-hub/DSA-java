package SORTING;

public class SortedArray {
    static void SortArray(int[] arr){
        int n = arr.length;
        int x = -1;
        int y = -1;
        if(n <= 1) return; // EDGE CASE
        for(int i=1;i<n;i++){
            if(arr[i-1] > arr[i]){
                if(x == -1){
                    x = i -1;
                    y = i;
                }
                else {
                    y = i;
                }
            }
        }
        //Swap x and y
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {10, 5, 6, 7, 8, 9, 3};
        SortArray(arr);
        for (int i : arr){
            System.out.print(i+" ");
        }
    }
}
