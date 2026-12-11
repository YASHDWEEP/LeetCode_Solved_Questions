
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();

        int i = 0; // Without replacement
        int j = 0; // With at most one replacement

        for (int k = 0; k < t.length(); k++) {

            char ch = t.charAt(k);

            // Match using the replacement-allowed state
            if (j < m && s.charAt(j) == ch) {
                j++;
            }

            // Allow one replacement
            j = Math.max(j, i + 1);

            // Match without replacement
            if (i < m && s.charAt(i) == ch) {
                i++;
            }

            if (j >= m) {
                return true;
            }
        }

        return false;
    }
}
