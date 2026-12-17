
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        // Step 1: Calculate adjacent differences
        long[] d = new long[n];

        for (int i = 1; i < n; i++) {
            d[i] = (long) nums[i] - nums[i - 1];
        }

        // Step 2: Create Left and Right DP arrays
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;
        }

        right[n - 1] = 1;

        for (int i = 0; i < n - 1; i++) {
            right[i] = 2;
        }

        // Step 3: Build Left DP
        for (int i = 2; i < n; i++) {

            if (d[i] == d[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Step 4: Build Right DP
        for (int i = n - 3; i >= 0; i--) {

            if (d[i + 1] == d[i + 2]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 5: Check possible replacements
        int ans = Math.min(n, 3);

        for (int i = 0; i < n; i++) {

            // Existing arithmetic subarrays
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            // Case 1: Extend from left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Case 2: Extend from right
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Case 3: Join left and right
            if (i > 0 && i < n - 1) {

                long diff = (long) nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {

                    diff /= 2;

                    int len = 3;

                    // Extend left side
                    if (i > 1 && d[i - 1] == diff) {
                        len += left[i - 1] - 1;
                    }

                    // Extend right side
                    if (i < n - 2 && d[i + 2] == diff) {
                        len += right[i + 1] - 1;
                    }

                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}
