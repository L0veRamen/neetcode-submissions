class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (true) {
            int s = numbers[left] + numbers[right];
            if (s == target) {
                return new int[] {left + 1, right + 1}; // 题目要求下标从 1 开始
            }
            if (s > target) {
                right--;
            } else {
                left++;
            }
        }
    }
}
