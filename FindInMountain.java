package DSA;

public class FindInMountain {
    public static void main(String[] args) {
      int[] arr = {1,2};
      int target = 3;

    }
    public static int binarySearch(int[] arr, int target, int low, int high) {
     int s= low;
     int e= high;
     boolean isAsc = arr[s]<arr[e];
     while (s<=e){
         int mid = (s+e)/2;
         if (arr[mid]==target){
             return mid;
         }
         if(isAsc){
             if(target<arr[mid]){
                 e = mid-1;
             }
             else{
                 s = mid+1;
             }
         }
         else{
             if(target<arr[mid]){
                 s = mid+1;
             }
             else{
                 e = mid-1;
             }
         }
     }
    return -1;
    }
}
