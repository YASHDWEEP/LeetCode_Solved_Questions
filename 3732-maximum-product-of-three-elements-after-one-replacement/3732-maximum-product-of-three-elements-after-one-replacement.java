class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long max = Long.MIN_VALUE;
        
        // Only try positions that matter
        int[] positions = {0, 1, 2, n-3, n-2, n-1};
        
        for (int pos : positions) {
            if (pos >= n) continue;
            
            int orig = nums[pos];
            
            nums[pos] = -100000;
            max = Math.max(max, calc(nums));
            
            nums[pos] = 100000;
            max = Math.max(max, calc(nums));
            
            nums[pos] = orig;
        }
        
        return max;
    }
    
    private long calc(int[] nums) {
        int n = nums.length;
        return Math.max(
            (long)nums[n-1] * nums[n-2] * nums[n-3],
            (long)nums[0] * nums[1] * nums[n-1]
        );
    }
}