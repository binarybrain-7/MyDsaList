class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] allowed = new boolean[128][128];
        for (char[] pair : mappings) {
            allowed[pair[0]][pair[1]] = true;
        }

        for (int start = 0; start <= n - m; start++) {
            boolean matches = true;
            for (int j = 0; j < m; j++) {
                char targetChar = s.charAt(start + j);
                char subChar = sub.charAt(j);
                if (subChar != targetChar && !allowed[subChar][targetChar]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return true;
            }
        }

        return false;
    }
}