package Array;

public class passingArrayToMethods {
    public static void change(int shivam[]){
        shivam[1] = 45;
    }
    public static void main(String[] args) {
        int arr[] = {1,3,7,9,6};
        System.out.println(arr[1]);
        change(arr);
        System.out.println(arr[1]);
    }
}
