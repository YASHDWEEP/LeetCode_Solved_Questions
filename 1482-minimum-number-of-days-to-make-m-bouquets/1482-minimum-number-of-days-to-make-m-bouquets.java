
class Solution {

    public int count_B(int[] bloomDay, int day, int k) {
        int cnt = 0;
        int b_c = 0;

        for (int i : bloomDay) {
            if (i <= day) {
                cnt++;
            } else {
                b_c += cnt / k;
                cnt = 0;
            }
        }

        b_c += cnt / k;
        return b_c;
    }

    public int minDays(int[] bloomDay, int m, int k) {

        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int min = 1;
        int max = 1;

        for (int i : bloomDay) {
            max = Math.max(i, max);
        }

        int ans = -1;

        while (min <= max) {

            int day = min + (max - min) / 2;

            int count = count_B(bloomDay, day, k);

            if (count >= m) {
                ans = day;
                max = day - 1;
            } else {
                min = day + 1;
            }
        }

        return ans;
    }
}
