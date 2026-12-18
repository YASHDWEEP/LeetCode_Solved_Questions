class Solution {
    public int jump(int[] nums) {
        int dur = 0;
        int curr = 0;
        int jump = 0;
        if (nums.length == 1) {
            return 0;
        }
        for (int i = 0; i < nums.length - 1; i++) {
            dur = Math.max(dur, nums[i] + i);
            if (i == curr) {
                jump++;
                curr = dur;
            }
        }
        return jump;
    }
}