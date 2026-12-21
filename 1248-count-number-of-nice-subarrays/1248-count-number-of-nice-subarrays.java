class Solution {
    public int count_arrays(int[] nums, int goal) {
        int sum = 0;
        int count = 0;
        int left = 0, right = 0;
        if (goal < 0) {
            return 0;
        }
        while (right < nums.length) {
            sum += nums[right] % 2;
            while (sum > goal) {
                sum -= nums[left] % 2;
                left = left + 1;
            }
            if (sum <= goal) {
                count += right - left + 1;
            }
            right++;
        }
        return count;
    }

    public int numberOfSubarrays(int[] nums, int k) {
        return count_arrays(nums, k) - count_arrays(nums, k - 1);

    }
}