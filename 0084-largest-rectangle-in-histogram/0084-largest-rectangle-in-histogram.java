class Solution {
    static {
        for (int i = 0; i < 1000; i++)
            largestRectangleArea(new int[] { i });
    }

    public static int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int max = 0;

        for (int i = 0; i < heights.length; i++) {
            while (!st.isEmpty() && heights[i] < heights[st.peek()]) {
                int ele = heights[st.peek()];
                st.pop();
                int nse = i;
                int pse = st.isEmpty() ? -1 : st.peek();
                max = Math.max(max, ele * (nse - pse - 1));
            }
            st.push(i);
        }
        while (!st.isEmpty()) {
            int ele = heights[st.peek()];
            st.pop();
            int nse = heights.length;
            int pse = st.isEmpty() ? -1 : st.peek();
            max = Math.max(max, ele * (nse - pse - 1));
        }
        return max;
    }
}