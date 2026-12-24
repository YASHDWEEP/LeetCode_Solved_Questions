
import java.util.*;

class Solution {

    public final long mod = 1000000007L;

    public int[] previous_smaller(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int[] pse = new int[arr.length];
        int n = arr.length;

        int i = 0;

        while (i < n) {

            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                pse[i] = -1;
            } else {
                pse[i] = st.peek();
            }

            st.push(i);
            i++;
        }

        return pse;
    }

    public int[] next_smaller(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int[] nse = new int[arr.length];
        int n = arr.length;

        int i = n - 1;

        while (i >= 0) {

            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                nse[i] = n;
            } else {
                nse[i] = st.peek();
            }

            st.push(i);
            i--;
        }

        return nse;
    }

    public int sumSubarrayMins(int[] arr) {

        int n = arr.length;

        int[] nse = next_smaller(arr);
        int[] pse = previous_smaller(arr);

        long total = 0;

        for (int i = 0; i < n; i++) {

            int left = i - pse[i];
            int right = nse[i] - i;

            long contribution =
                ((long) left * right * arr[i]) % mod;

            total = (total + contribution) % mod;
        }

        return (int) total;
    }
}
