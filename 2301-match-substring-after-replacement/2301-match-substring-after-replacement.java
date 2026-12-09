
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store allowed replacements
        for (char[] mapping : mappings) {
            map[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible window
        for (int i = 0; i <= n - m; i++) {

            boolean found = true;

            for (int j = 0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                if (original != target &&
                    !map[original][target]) {

                    found = false;
                    break;
                }
            }

            if (found) {
                return true;
            }
        }

        return false;
    }
}
