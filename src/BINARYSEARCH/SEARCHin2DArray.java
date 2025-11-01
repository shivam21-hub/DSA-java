package BINARYSEARCH;

public class SEARCHin2DArray {

    // IF BOTH ROW AND COLUMN ARE SORTED THEN USE THIS AAPROACH
    static boolean Search2(int[][] arr, int target){
        int n = arr.length, m = arr[0].length;
        int i =  0, j = m-1;
        while(i < n && j >= 0){
            if (arr[i][j] == target) return true;
            else if (target < arr[i][j]) {
                j --; // move left
            }
            else i++; // move down
        }
        return false;
    }

    // IF ONLY ROWS ARE SORTED THE USE THS APPROACH
    static boolean Search1(int[][] a , int target){
        int n = a.length, m = a[0].length;
        int st =0, end = n * m - 1;

        while (st <= end){
            int mid = st + (end - st)/2;
            int midEle = a[mid/m][mid%m];
            if(target == midEle) return true;
            else if (target > midEle){
                st = mid + 1;
            }
            else end = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] matr = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        int target = 60;
        System.out.println(Search1(matr, target));
        System.out.println(Search2(matr, target));

    }
}
