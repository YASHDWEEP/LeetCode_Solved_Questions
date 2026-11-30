class Solution {

    public int r_q(int[] nums, int capacity) {
        int sum = 0;
        int days = 1;
        for (int n : nums) {

            if (sum + n > capacity) {
                days++;
                sum = n;
            } else {
                sum += n;
            }
        }

        return days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int max = 0;
        int total_weight = 0;
        for (int i : weights) {
            max = Math.max(max, i);
            total_weight += i;
        }
        int min = max;
        int max_x = total_weight;
        int ans = 0;
        while (min <= max_x) {
            int mid = min + (max_x - min) / 2;
            int count = r_q(weights, mid);
            if (count <= days) {
                ans = mid;
                max_x = mid - 1;
            } else {
                min = mid + 1;
            }
        }
        return ans;
    }
}