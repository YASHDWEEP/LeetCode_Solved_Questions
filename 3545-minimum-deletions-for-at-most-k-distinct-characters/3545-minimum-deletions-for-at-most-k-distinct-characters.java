class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Step 1: Calculate frequency
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Step 2: Store non-zero frequencies
        List<Integer> list = new ArrayList<>();

        for (int i : freq) {
            if (i > 0) {
                list.add(i);
            }
        }

        // Step 3: If distinct characters <= k
        if (list.size() <= k) {
            return 0;
        }

        // Step 4: Sort frequencies
        Collections.sort(list);

        // Step 5: Remove smallest frequencies
        int del = list.size() - k;
        int ans = 0;

        for (int i = 0; i < del; i++) {
            ans += list.get(i);
        }

        return ans;
    }
}