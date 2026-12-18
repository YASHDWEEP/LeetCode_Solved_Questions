class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int cnt = 1;
        int free_time = intervals[0][1];
        for (int i = 01; i < intervals.length; i++) {
            if (intervals[i][0] >= free_time) {
                free_time = intervals[i][1];
                cnt++;
            }
        }
        return intervals.length - cnt;
    }
}