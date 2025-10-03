package DSA;

public class infiniteArray {
    public static void main(String[] args) {
      int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int target = 7;
     int ans =   range(arr, target);
     System.out.println(ans);
      
    }
    public static int range(int[] arr,int target)
    {
        int s =0;
        int e =1;
        while(e < arr.length && target > arr[e])
        {
            int temp = e+1;
             e = e+ (e-s+1)*2;
             s = temp;

        }
    return binary(arr,target,s,e);
    }
    public static int binary(int[] arr,int target,int s,int e){
        while (s<=e) {
            int m = (s+e)/2;
            if(target > arr[m]){
                s = m+1;
            }
            else if(target < arr[m]){
                e = m -1;
            }
            else{
                return m;
            }
        }
        return -1;
    }
}
