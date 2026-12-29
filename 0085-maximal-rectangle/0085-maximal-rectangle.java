class Solution {
    public int maximalRectangle(char[][] matrix) {
        int[][] prefix = new int[matrix.length][matrix[0].length];
        for (int j = 0; j < matrix[0].length; j++) {
            int sum = 0;
            for (int i = 0; i < matrix.length; i++) {
                sum += matrix[i][j] - '0';
                if (matrix[i][j] == '0') {
                    sum = 0;
                }
                prefix[i][j] = sum;
            }
        }
        int max = 0;
        for (int i = 0; i < matrix.length; i++) {
            max = Math.max(largestRectangleArea(prefix[i]), max);
        }
        return max;
    }

    public  int largestRectangleArea(int[] heights) {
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