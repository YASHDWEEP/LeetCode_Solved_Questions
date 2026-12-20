class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxlen = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] hash = new int[256];
            Arrays.fill(hash, 0);
        
            for (int j = i; j < s.length(); j++) {
                int index = s.charAt(j); 
                if (hash[index] == 1) {
                    break;
                }
                hash[index] = 1;
                maxlen = Math.max(j - i + 1, maxlen);

            }
        }
        return maxlen;
    }
}