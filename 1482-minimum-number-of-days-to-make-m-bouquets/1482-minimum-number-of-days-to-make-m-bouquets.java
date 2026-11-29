class Solution {

    public int possible_bouquets(int[] bloomDay, int day, int k) {
        int bouquets = 0;
        int sum = 0;
        int cnt = 0;
        for (int i = 0; i < bloomDay.length; i++) {
            if (bloomDay[i] <= day) {
                cnt++;
            } else {
                bouquets += (cnt / k);
                cnt = 0;
            }
        }
        bouquets += (cnt / k);
        return bouquets;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if ((long) k * m > n) {
            return -1;
        }
        int min = 1;
        int max = 1;

        for (int i : bloomDay) {
            max = Math.max(i, max);
        }
        int ans = -1 ; 
        while (min <= max) {
            int mid = min + (max - min) / 2;
            int count = possible_bouquets(bloomDay, mid, k);

           
            if (count  >=m){
                ans = mid ; 
                max = mid - 1 ; 
            }else {
                min = mid +1 ; 
            }
        }
        return ans;
    }
}