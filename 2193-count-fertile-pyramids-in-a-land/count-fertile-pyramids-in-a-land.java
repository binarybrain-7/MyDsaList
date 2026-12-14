class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (m < 2 || n < 3) {
            return 0;
        }

        int total = 0;

        // 1. Regular pyramids: apex at (r, c) (topmost), expanding downward
        int[][] pyr = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int downLeft  = (r + 1 < m && c - 1 >= 0) ? pyr[r + 1][c - 1] : 0;
                    int downMid   = (r + 1 < m)               ? pyr[r + 1][c]     : 0;
                    int downRight = (r + 1 < m && c + 1 < n)  ? pyr[r + 1][c + 1] : 0;
                    pyr[r][c] = 1 + Math.min(downMid, Math.min(downLeft, downRight));
                    if (pyr[r][c] > 1) {
                        total += pyr[r][c] - 1;
                    }
                }
            }
        }

        // 2. Inverse pyramids: apex at (r, c) (bottommost), expanding upward
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int upLeft  = (r - 1 >= 0 && c - 1 >= 0) ? inv[r - 1][c - 1] : 0;
                    int upMid   = (r - 1 >= 0)               ? inv[r - 1][c]     : 0;
                    int upRight = (r - 1 >= 0 && c + 1 < n)  ? inv[r - 1][c + 1] : 0;
                    inv[r][c] = 1 + Math.min(upMid, Math.min(upLeft, upRight));
                    if (inv[r][c] > 1) {
                        total += inv[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}