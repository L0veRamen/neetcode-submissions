class Solution {
    public int search(int[] nums, int target) {
        int left = -1;
        int right = nums.length - 1;
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            int x = nums[mid];
            int last = nums[right];
            if (target > last && last >= x) {
                right = mid;
            } else if (x > last && last >= target) {
                left = mid;
            } else if (x >= target) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return nums[right] == target ? right : -1;
    }
}
