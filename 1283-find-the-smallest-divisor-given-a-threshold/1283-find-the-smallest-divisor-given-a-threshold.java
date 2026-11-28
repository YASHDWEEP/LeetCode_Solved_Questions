class Solution {
    public int sum(int[] nums , int n ){
        int sum = 0 ; 
        for (int i : nums){
            sum += Math.ceil((double)i/n); 
        }
        return sum ; 
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1; 
        int high = Integer.MIN_VALUE; 
        for (int n : nums){
           
            if (n > high){
                high = n ; 
            }
        }
        int ans = -1 ; 
        while (low <= high){
            int mid = low + (high - low) / 2 ; 
            int sum = sum (nums, mid);
            if (sum <= threshold){
                ans = mid ; 
                high = mid - 1; 
            }else {
                low = mid +1 ; 
            }
        } 
        return ans ; 
    }
}