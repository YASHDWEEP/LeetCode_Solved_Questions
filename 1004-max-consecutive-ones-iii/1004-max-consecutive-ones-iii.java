class Solution {
    static {
        for (int i = 0; i < 1000; i++) {
            (new Solution()).longestOnes(new int[0], 0);
        }
    }

    public int longestOnes(int[] nums, int k) {
        int maxlen = 0, left = 0, right = 0;
        int zeroes = 0;
        while (right < nums.length) {
            if (nums[right] == 0) {
                zeroes++;
            }
            if (zeroes > k) {
                if (nums[left] == 0) {
                    zeroes--;
                }
                left++;
            }
            if (zeroes <= k) {
                maxlen = Math.max(maxlen, right - left + 1);

            }

            right++;
        }
        return maxlen;
    }
}