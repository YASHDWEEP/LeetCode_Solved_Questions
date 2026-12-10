class Solution {
    public int singleNumber(int[] nums) {
        //     int ans = 0;
        //     for (int n : nums) {
        //         ans = ans ^ n;
        //     }
        //     return ans;

        Arrays.sort(nums);
        for (int i = 1; i < nums.length - 1; i += 2) {
            if (nums[i] != nums[i - 1]) {
                return nums[i - 1];
            }

        }
        return nums[nums.length - 1];

    }
}