package Array;

public class countX {
    public static void main(String[] args) {
        int arr[] = {1,2,1,1,4,2,1,5,1};
        int x= 1;
        int count = 0;
        for(int i=0;i< arr.length;i++){
            if(arr[i]==x){
                count ++;
            }
        }
        System.out.println("Count of "+x+" is : "+count);
    }
}
