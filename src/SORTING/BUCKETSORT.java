package SORTING;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class BUCKETSORT {
    static void BucketSort(float[] arr){
        int n = arr.length;
        // Buckets
        ArrayList<Float>[] Buckets = new ArrayList[n];
        // Creates empty Buckets
        for(int i =0;i< n;i++){
            Buckets[i] = new ArrayList<Float>();
        }
        // Add elemmemts into Buckets
        for(int i =0;i< n;i++){
            int Bucket_Index = (int) arr[i]*n;
            Buckets[Bucket_Index].add(arr[i]);
        }

        // sort each bucket individually
        for (ArrayList<Float> bucket : Buckets) {
            Collections.sort(bucket);
        }

        // Merge all buckets to get final sorted array
        int index =0;
        for (int i=0;i<Buckets.length;i++){
            ArrayList<Float> currBucket = Buckets[i];
            for (int j=0;j<currBucket.size();j++){
                arr[index++] = currBucket.get(j);
            }

        }

    }
    public static void main(String[] args) {
        float[] arr = {0.5f, 0.4f, 0.3f, 0.2f, 0.11f};
        BucketSort(arr);
        System.out.println("After Sorting");
        for (float i : arr){
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
