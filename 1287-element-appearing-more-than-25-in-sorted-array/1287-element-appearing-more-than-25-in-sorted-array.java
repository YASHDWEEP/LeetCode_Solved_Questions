class Solution {
    public int findSpecialInteger(int[] arr) {
        int[] freq = new int[1000005];
        int len = arr.length;
        int quarterly = (int)((0.25 * len) + 1.00);
        for (int n : arr) {
            freq[n]++;
        }
        for (int i = 0; i < len; i++) {
            if (freq[arr[i]] >= quarterly) {
                return arr[i];
            }
        }
        return -1;
    }
}