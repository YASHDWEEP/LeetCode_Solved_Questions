
class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long endingHere = 0;
        long ans = 0;

        for (int i = 0; i < s.length(); i++) {

            int ch = s.charAt(i) - 'a';

            endingHere += i - last[ch];

            ans += endingHere;

            last[ch] = i;
        }

        return ans;
    }
}
