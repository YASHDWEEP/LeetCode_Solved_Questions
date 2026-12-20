class Solution {
    public int lengthOfLongestSubstring(String s) {
        int res = 0;
        if(s.length()==1)return 1;
        Set<Character> set = new HashSet<>();
        for (int i = 0; i < s.length() - 1; i++) {
            int j = i + 1;
            set.add(s.charAt(i));
            while (j < s.length() && !set.contains(s.charAt(j))) {
                set.add(s.charAt(j));
                j++;
            }
            res = Math.max(res, j - i);
            set.clear();
        }

        return res;
    }
}