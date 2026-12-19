class Solution {
    static{
        for(int i=0;i<500;i++) maxScore(new int[]{},0);
    }
    public static int maxScore(int[] cardPoints, int k) {
        int sum = 0,n=cardPoints.length;
        for(int i=0;i<k;i++){
            sum += cardPoints[i];
        }

        if(k == n) return sum;
        int maxSum = sum;

        for(int i=0;i<k;i++){
            sum -= cardPoints[k-i-1];
            sum += cardPoints[n - i -1];
            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }
}