package DSA;
//leetcode 162
public class findPeakElement {
    public static void main(String[] args) {
        int[] arr = {5,1,3};
       int ans = findPeakElement(arr);
       System.out.println(ans);
    }
    public  static int findPeakElement(int[] arr) {
        int s = 0;
    int e = arr.length-1;
    while(s < e) {
        int mid = (s+e)/2;
        if(arr[mid] > arr[mid+1]) {
            e = mid;
        }
        else{
            s = mid+1;
        }
    }
    return s;
    }
}
