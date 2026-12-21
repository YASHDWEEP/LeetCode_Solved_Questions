
import java.util.*;

class Solution {

    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {

        memo = new HashMap<>();

        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(
        String s1, String s2,
        int i, int j, int diff
    ) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean result = false;

        // 1. Parse numbers from s1
        int num = 0;

        for (int p = i;
             p < s1.length() &&
             p < i + 3 &&
             Character.isDigit(s1.charAt(p)); p++) {

            num = num * 10 + s1.charAt(p) - '0';

            if (dfs(s1, s2, p + 1, j, diff + num)) {
                result = true;
                break;
            }
        }

        // 2. Parse numbers from s2
        num = 0;

        if (!result) {

            for (int p = j;
                 p < s2.length() &&
                 p < j + 3 &&
                 Character.isDigit(s2.charAt(p)); p++) {

                num = num * 10 + s2.charAt(p) - '0';

                if (dfs(s1, s2, i, p + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        // 3. Consume a letter from s2
        if (!result &&
            diff > 0 &&
            j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            result = dfs(s1, s2, i, j + 1, diff - 1);
        }

        // 4. Consume a letter from s1
        if (!result &&
            diff < 0 &&
            i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            result = dfs(s1, s2, i + 1, j, diff + 1);
        }

        // 5. Match both letters
        if (!result &&
            diff == 0 &&
            i < s1.length() &&
            j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            result = dfs(s1, s2, i + 1, j + 1, 0);
        }

        memo.put(key, result);

        return result;
    }
}
