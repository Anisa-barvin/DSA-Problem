package DSA;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        quick(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void quick(int[] arr, int left, int right) {
        if(left >= right) {
            return;
        }
        int s = left;
        int e = right;
        int m = (s+e)/2;
        int pivot = arr[m];
        while(s <= e) {
            while (arr[s] < pivot) {
                s++;
            }
            while (arr[e] > pivot) {
                e--;
            }
            if(s<=e){
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;
            }
        }

        quick(arr,left,e);
        quick(arr,s,right);

    }
}
