import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Map<Long, Boolean> memo = new HashMap<>();
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Map<Long, Boolean> memo) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        // Safe 64-bit key: i in [0..40], j in [0..40], diff in [-2000..2000]
        long key = (((long) i * 45L + j) * 5000L) + (diff + 2500L);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean ans = false;
        boolean s1IsDigit = i < n1 && Character.isDigit(s1.charAt(i));
        boolean s2IsDigit = j < n2 && Character.isDigit(s2.charAt(j));

        // 1. Both aligned at letters (diff == 0): characters must be identical.
        if (diff == 0 && i < n1 && !s1IsDigit && j < n2 && !s2IsDigit) {
            ans = s1.charAt(i) == s2.charAt(j) && dfs(s1, s2, i + 1, j + 1, 0, memo);
        } else {
            // 2. s1 has surplus wildcard/chars to cover (diff > 0) -> s2 consumes 1 letter.
            if (diff > 0 && j < n2 && !s2IsDigit) {
                ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
            // 3. s2 has surplus wildcard/chars to cover (diff < 0) -> s1 consumes 1 letter.
            if (!ans && diff < 0 && i < n1 && !s1IsDigit) {
                ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
            // 4. Expand a digit run in s1 (all prefix splits).
            if (!ans && s1IsDigit) {
                int num = 0;
                for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                    num = num * 10 + (s1.charAt(k) - '0');
                    if (dfs(s1, s2, k + 1, j, diff + num, memo)) {
                        ans = true;
                        break;
                    }
                }
            }
            // 5. Expand a digit run in s2 (all prefix splits).
            if (!ans && s2IsDigit) {
                int num = 0;
                for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                    num = num * 10 + (s2.charAt(k) - '0');
                    if (dfs(s1, s2, i, k + 1, diff - num, memo)) {
                        ans = true;
                        break;
                    }
                }
            }
        }

        memo.put(key, ans);
        return ans;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        // Official LeetCode examples
        assertCase(sol, "internationalization", "i18n", true, "Example 1");
        assertCase(sol, "l123e", "44", true, "Example 2");
        assertCase(sol, "a5b", "c5b", false, "Example 3");

        // Edge & boundary cases
        assertCase(sol, "a", "a", true, "Single equal letter");
        assertCase(sol, "a", "b", false, "Single different letter");
        assertCase(sol, "1", "a", true, "Digit vs letter");
        assertCase(sol, "ab", "2", true, "Letters vs exact length");
        assertCase(sol, "12", "12", true, "Identical digit runs");
        assertCase(sol, "112", "121", true, "Different digit splits summing to 4");
        assertCase(sol, "a2c", "3", true, "Letters + digit matching total length");
        assertCase(sol, "a2b", "a3", false, "Length mismatch");
        assertCase(sol, "999", "999", true, "Max 3-digit runs");
        assertCase(sol, "b1", "1a", false, "Misaligned letter positions");
        assertCase(sol, "a1b", "1bb", true, "Wildcard bridges differing first letter");
        assertCase(sol, "a1b", "1ab", false, "Wildcard cannot fix mismatched middle letter");
        assertCase(sol, "1a1", "a2", true, "Split wildcard around letter");
        assertCase(sol, "123", "6", true, "123 -> 1+2+3 == 6");
        assertCase(sol, "123", "7", false, "Sum mismatch");

        System.out.println("ALL TESTS PASSED");
    }

    private static void assertCase(Solution sol, String s1, String s2, boolean expected, String name) {
        boolean actual = sol.possiblyEquals(s1, s2);
        if (actual != expected) {
            throw new AssertionError(
                "FAIL [" + name + "] (" + s1 + ", " + s2 + "): expected " + expected + ", got " + actual
            );
        }
        System.out.println("PASS [" + name + "]");
    }
}