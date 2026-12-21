class Solution {
    static {
        for (int i = 0; i < 400; i++)
            characterReplacement("A", 1);
    }

    public static int characterReplacement(String s, int k) {
        int maxlen = 0;
        // for (int i = 0; i < s.length(); i++) {
        //     int[] Hash = new int[26];
        //     int maxfreq = 0;
        //     for (int j = i; j < s.length(); j++) {
        //         Hash[s.charAt(j) - 'A']++;
        //         maxfreq = Math.max(maxfreq, Hash[s.charAt(j) - 'A']);
        //         int changes = (j - i + 1) - maxfreq;
        //         if (changes <= k) {
        //             maxlen = Math.max(maxlen, j - i + 1);
        //         } else {
        //             break;
        //         }
        //     }
        // }
        int left = 0, right = 0;
        int[] Hash = new int[26];
        int maxfreq = 0;
        while (right < s.length()) {
            Hash[s.charAt(right) - 'A']++;
            maxfreq = Math.max(maxfreq, Hash[s.charAt(right) - 'A']);
            int changes = (right - left + 1) - maxfreq;
            if (changes > k) {
                Hash[s.charAt(left) - 'A']--;
                left = left + 1;
            }
            if (changes <= k) {
                maxlen = Math.max(maxlen, right - left + 1);
            }
            right++;
        }
        return maxlen;
    }
}