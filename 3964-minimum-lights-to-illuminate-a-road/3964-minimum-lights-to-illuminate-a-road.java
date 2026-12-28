class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n];

        // Step 1: Mark illumination ranges
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {

                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;

                if (r + 1 < n) {
                    diff[r + 1]--;
                }
            }
        }

        // Step 2: Prefix sum and count dark segments
        int sum = 0;
        int cnt = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            sum += diff[i];

            if (sum == 0) {
                cnt++;
            } else {

                ans += (cnt + 2) / 3;
                cnt = 0;
            }
        }

        // Handle remaining dark segment
        ans += (cnt + 2) / 3;

        return ans;
    }
}