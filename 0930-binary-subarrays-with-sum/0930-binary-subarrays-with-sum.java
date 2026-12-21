class Solution {
    public int count_arrays(int[] nums, int goal) {
        int sum = 0;
        int count = 0;
        int left = 0, right = 0;
        if (goal < 0) {
            return 0;
        }
        while (right < nums.length) {
            sum += nums[right];
            while (sum > goal) {
                sum -= nums[left];
                left = left + 1;
            }
            if (sum <= goal) {
                count += right - left + 1;
            }
            right++;
        }
        return count;
    }

    public int numSubarraysWithSum(int[] nums, int goal) {
        return count_arrays(nums, goal) - count_arrays(nums, goal - 1);

    }
}