package DSA;

public class SearchInRoatedSortedArray {
    public static void main(String[] args) {
        int[] arr = { 3,5,1};
        int target = 3;
        int ans = search(arr, target);
        System.out.println(ans);

    }
    public  static int search(int[] nums, int target) {
        int peak = searchs(nums);
        if(peak == -1)
        {
            return binary(nums,target,0,nums.length-1);
        }

        if(nums[peak] == target){
            return peak;
        }
        int first = binary(nums,target,0,peak);
        if(first == -1)
        {
            return binary(nums,target,peak+1,nums.length-1);
        }
        return first;
    }

    public static int searchs(int[] nums)
    {
        int start = 0, end = nums.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if(mid < end && nums[mid] > nums[mid + 1] ) {
                return mid;
            }
            if(mid > start && nums[mid] < nums[mid - 1]  ) {
                return mid-1;
            }

            if(nums[mid] >= nums[start]){
                start = mid+1;
            }
            else{
                end = mid-1;
            }

        }
        return -1;
    }
    public static int binary(int[] nums, int target,int start, int end) {

        while(start <= end) {
            int mid = start + (end - start) / 2;
            if(nums[mid] == target) {
                return mid;
            }

            if(target < nums[mid]) {
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }


        }
        return -1;
    }

}
