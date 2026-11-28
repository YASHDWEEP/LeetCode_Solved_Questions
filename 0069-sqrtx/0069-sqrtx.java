class Solution {
    public int mySqrt(int x) {
        int ans = 0;
        if (x == 1) {
            return 1;
        }
        int left = 1;
        int right = x;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if ((long) mid * mid <= x) {
                ans = mid;
            }
            if ((long)mid * mid > x) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}