import java.util.*;

class Solution {

    public long subArrayRanges(int[] nums) {

        return sumOfExtremes(nums, true)
             - sumOfExtremes(nums, false);
    }

    private long sumOfExtremes(int[] nums, boolean findMax) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> st = new Stack<>();

        // Previous greater or smaller boundary
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                (findMax
                    ? nums[st.peek()] <= nums[i]
                    : nums[st.peek()] >= nums[i])) {

                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        st.clear();

        // Next greater-or-equal or smaller-or-equal boundary
        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                (findMax
                    ? nums[st.peek()] < nums[i]
                    : nums[st.peek()] > nums[i])) {

                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {

            long leftCount = i - left[i];
            long rightCount = right[i] - i;

            sum += (long) nums[i] * leftCount * rightCount;
        }

        return sum;
    }
}