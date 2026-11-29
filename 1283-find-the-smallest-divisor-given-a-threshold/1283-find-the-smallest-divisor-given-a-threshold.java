class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int max = 1;
        for (int n : nums) {
            max = Math.max(max, n);
        }
        int low = 1;
        int high = max;
        int ans = max;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long sum = 0;
            for (int n : nums) {
                sum += (n +  (long)mid -1) / mid;
            }

            if (sum <= threshold) {
                ans  = mid ;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}