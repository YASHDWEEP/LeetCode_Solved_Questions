class Solution {
    public int[] nse(int[] nums){
        int n =nums.length;
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[n];
        for(int i=n-1;i>=0;i--){
           while(!st.isEmpty() && nums[st.peek()]>nums[i]){
            st.pop();
           }
           ans[i] = st.isEmpty() ? n : st.peek();

           st.push(i);
        }
        return ans;
    }
    public int[] pse(int[] nums){
        int n =nums.length;
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
           while(!st.isEmpty() && nums[st.peek()]>=nums[i]){
            st.pop();
           }
           ans[i] = st.isEmpty() ? -1 : st.peek();

           st.push(i);
        }
        return ans;

    }
    public int sumSubarrayMins(int[] arr) {
        /*int n=arr.length;
        long sum=0;
        int mod=1_000_000_007;
        int[] prev=pse(arr);
        int[] nxt=nse(arr);
        for(int i=0;i<n;i++){
            int left= i-prev[i];
            int right=nxt[i]-i;
           long contribution = (long) arr[i] * left * right;

            sum = (sum + contribution) % mod;
           
        }
        
        return (int) sum;*/
        int n = arr.length;
        int mod = (int)1e9+7;
        int[] right = new int[n + 1];
        int[] left = new int[n + 1];
        int[] sum = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            right[i + 1] = arr[i];
        }
        int res = 0;
        for (int i = 1; i <= n; i++) {
            int curr = right[i];
            int j = i - 1;
            while (right[j] >= curr) {
                j = left[j];
            } 
            left[i] = j;
            sum[i] = sum[j] + curr * (i - j);
            res = (res + sum[i]) % mod;
        }
        return res;
        
    }
}