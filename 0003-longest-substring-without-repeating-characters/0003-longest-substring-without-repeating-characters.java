class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0, r = 0;
        Map<Character, Integer> map = new HashMap<>();
        // if (s.length() == 1) {
        //     return 1;
        // }
        int maxlen = 0;
        while (r < s.length()) {
            if (map.containsKey(s.charAt(r))) {
                if (map.get(s.charAt(r)) >= l) {
                    l = map.get(s.charAt(r)) + 1;
                    // map.put(s.charAt(r), l);
                }
            }

            maxlen = Math.max(maxlen, r - l + 1);
            map.put(s.charAt(r), r);
            r++;
        }
        return maxlen ;
    }
}