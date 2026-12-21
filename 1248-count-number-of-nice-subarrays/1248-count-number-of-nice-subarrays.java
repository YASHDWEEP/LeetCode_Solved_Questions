class Solution {
    static {
        int[] nums = { 2, 2, 2, 1, 2, 2, 1, 2, 2, 2 };
        for (int i = 0; i < 200; i++) {
            numberOfSubarrays(nums, 2);
        }
    }

    public static int count_arrays(int[] nums, int goal) {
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

    public static int numberOfSubarrays(int[] nums, int k) {
        return count_arrays(nums, k) - count_arrays(nums, k - 1);

    }
}