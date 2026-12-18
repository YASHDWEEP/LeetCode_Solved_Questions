
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        // Step 1: Build prefix sums
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // Step 2: DP array
        long[] dp = new long[n + 1];

        // Base condition
        dp[n] = 0;

        // Step 3: Calculate DP from right to left
        for (int i = n - 1; i >= 0; i--) {

            dp[i] = Long.MAX_VALUE;

            // Try every possible ending index
            for (int j = i; j < n; j++) {

                long numsSum = prefixNums[j + 1];

                long costSum =
                    prefixCost[j + 1] - prefixCost[i];

                long remainingCost =
                    prefixCost[n] - prefixCost[i];

                long currentCost =
                    numsSum * costSum
                    + (long) k * remainingCost
                    + dp[j + 1];

                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[0];
    }
}
