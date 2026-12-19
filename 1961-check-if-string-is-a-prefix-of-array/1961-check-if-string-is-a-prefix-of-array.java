class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder result = new StringBuilder();
        for (String b : words) {
            result.append(b);
            if (result.length() > s.length()) {
                return false;
            }
            if (result.toString().equals(s)) {
                return true;
            }
        }
        return false;
    }
}