class Solution {
    public int singleNumber(int[] nums) {
        int ones = 0;
        int two = 0;
        for (int n : nums) {
            ones = (ones ^ n) & ~two;
            two = (two ^ n) & ~ones;
        }
        return ones;
    }
}