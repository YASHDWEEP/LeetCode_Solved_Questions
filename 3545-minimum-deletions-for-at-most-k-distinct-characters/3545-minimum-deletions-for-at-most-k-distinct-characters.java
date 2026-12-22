class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        int del = Math.max(0, distinct - k);
        int sum = 0;
        int start = 26 - distinct;

        for (int i = start; i < start + del; i++) {
            sum += freq[i];
        }

        return sum ;
    }
}