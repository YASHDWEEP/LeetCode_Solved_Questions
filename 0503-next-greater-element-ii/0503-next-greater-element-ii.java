class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int j = nums.length * 2 - 1;
        int n = nums.length;
        int[] nge_2 = new int[n];
        Stack<Integer> st = new Stack<>();
        while (j >= 0) {
            int i = j % n;
            while (!st.isEmpty() && st.peek() <= nums[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                nge_2[i] = -1;
            } else {
                nge_2[i] = st.peek();
            }
            st.push(nums[i]);
            j--;
        }
        return nge_2;
    }
}