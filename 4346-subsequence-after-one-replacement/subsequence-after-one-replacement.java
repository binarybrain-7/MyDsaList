class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // pref[i] = earliest index in t needed to match s[0..i], or -1 if impossible
        int[] pref = new int[n];
        int ti = 0;
        for (int i = 0; i < n; i++) {
            while (ti < m && t.charAt(ti) != s.charAt(i)) {
                ti++;
            }
            if (ti < m) {
                pref[i] = ti;
                ti++;
            } else {
                pref[i] = -1;
            }
        }

        // Already a subsequence without any replacement
        if (pref[n - 1] != -1) {
            return true;
        }

        // suff[i] = latest index in t needed to match s[i..n-1], or m if impossible
        int[] suff = new int[n];
        ti = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (ti >= 0 && t.charAt(ti) != s.charAt(i)) {
                ti--;
            }
            if (ti >= 0) {
                suff[i] = ti;
                ti--;
            } else {
                suff[i] = m;
            }
        }

        // Try replacing character at index i
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];

            boolean leftValid = (i == 0) || (left != -1);
            boolean rightValid = (i == n - 1) || (right != m);

            if (leftValid && rightValid && right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}