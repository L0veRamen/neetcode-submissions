class Solution {
    public int search(int[] nums, int target) {
       int i = lowerBound2(nums, target);
       return i < nums.length && nums[i] == target ? i : -1;
    }

    private int lowerBound2(int[]nums, int target){
        int left = 0, right = nums.length - 1; // closed [left, right]
        while(left <= right){
            /** 
            * nums[left - 1] < target
            * nums[right + 1] >= target
            */

            int mid = left + (right - left) / 2;
            if(nums[mid] < target){
                left = mid + 1;  // (mid, right)
            }else{
                right = mid - 1; // (left, mid)
            }
        }
        return left; // or right
    }
    


    private int lowerBound(int[]nums, int target){
        int left = -1, right = nums.length;  // open (left, right)
        while(left + 1< right){
            /** 
            * nums[left] < target
            * nums[right] >= target
            */

            int mid = left + (right - left) / 2;
            if(nums[mid] < target){
                left = mid;  // (mid, right)
            }else{
                right = mid; // (left, mid)
            }
        }
        return right; // or left + 1
    }
}
