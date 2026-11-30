
class Solution {

    public int largest_sum(int[] nums, int max_sum) {

        int sum_of_num = 0;
        int num = 1;

        for (int i = 0; i < nums.length; i++) {

            if (sum_of_num + nums[i] <= max_sum) {
                sum_of_num += nums[i];
            } else {
                num++;
                sum_of_num = nums[i];
            }
        }

        return num;
    }

    public int splitArray(int[] nums, int k) {

        int max = 0;
        int sum = 0;

        for (int n : nums) {
            max = Math.max(max, n);
            sum += n;
        }

        int low = max;
        int high = sum;
        int ans = sum;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int count = largest_sum(nums, mid);

            if (count <= k) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
