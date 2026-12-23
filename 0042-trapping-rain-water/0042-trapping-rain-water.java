class Solution {
    public int trap(int[] height) {
        int[] pref_max = new int[height.length];
        int[] suff_max = new int[height.length];
        pref_max[0] = height[0];
        for (int i = 1; i < height.length; i++) {
            if (pref_max[i - 1] >= height[i]) {
                pref_max[i] = pref_max[i - 1];
            } else {
                pref_max[i] = height[i];
            }
        }
        suff_max[height.length -1 ] = height[height.length - 1];

        for (int i = height.length - 2; i >= 0; i--) {
            if (suff_max[i + 1] >= height[i]) {
                suff_max[i] = suff_max[i + 1];
            } else {
                suff_max[i] = height[i];
            }
        }

        int sum = 0;

        for (int i = 0; i < height.length; i++) {
            int min = Math.min(pref_max[i], suff_max[i]);
            sum += min - height[i];
        }
        return sum;
    }
}