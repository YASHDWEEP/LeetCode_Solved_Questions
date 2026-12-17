
class Solution {
public:
    int longestArithmetic(vector<int>& nums) {

        int n = nums.size();

        // Step 1: Calculate adjacent differences
        vector<int> d(n, 0);

        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }

        // Step 2: Left and Right DP arrays
        vector<int> left(n, 2);
        vector<int> right(n, 2);

        left[0] = 1;
        right[n - 1] = 1;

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

        // Step 5: Try changing every index
        int ans = 3;

        for (int i = 0; i < n; i++) {

            // Existing arithmetic subarrays
            ans = max(ans, max(left[i], right[i]));

            // Case 1: Extend left
            if (i > 0) {
                ans = max(ans, left[i - 1] + 1);
            }

            // Case 2: Extend right
            if (i + 1 < n) {
                ans = max(ans, right[i + 1] + 1);
            }

            // Case 3: Join both sides
            if (i > 0 && i < n - 1) {

                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {

                    diff /= 2;

                    int len = 3;

                    // Extend the left part
                    if (i > 1 && diff == d[i - 1]) {
                        len += left[i - 1] - 1;
                    }

                    // Extend the right part
                    if (i < n - 2 && diff == d[i + 2]) {
                        len += right[i + 1] - 1;
                    }

                    ans = max(ans, len);
                }
            }
        }

        return ans;
    }
};
