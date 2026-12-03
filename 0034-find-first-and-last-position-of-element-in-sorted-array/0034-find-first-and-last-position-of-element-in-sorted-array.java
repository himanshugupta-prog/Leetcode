class Solution {
    public int firstPos(int[] nums,int target){
        int ans = -1;
        int start = 0;
        int last = nums.length-1;
        while(start<=last){
            int mid = start + (last - start)/2;
            if(nums[mid]==target){
                ans = mid;
                last = mid-1;
            }
            else if(nums[mid]>target){
                last = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return ans;
    }
    public int lastPos(int[] nums,int target){
        int ans = -1;
        int start = 0;
        int last = nums.length-1;
        while(start<=last){
            int mid = start + (last-start)/2;
            if(nums[mid]==target){
                ans = mid;
                start = mid+1;
            }
            else if(nums[mid]>target){
                last = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int[] ans = {firstPos(nums,target),lastPos(nums,target)};
        return ans;
    }
}