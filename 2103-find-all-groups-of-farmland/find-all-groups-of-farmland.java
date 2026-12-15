import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (land[r][c] == 1) {
                    int r1 = r, c1 = c;
                    int r2 = r, c2 = c;

                    // Extend bottom edge
                    while (r2 + 1 < m && land[r2 + 1][c1] == 1) {
                        r2++;
                    }

                    // Extend right edge
                    while (c2 + 1 < n && land[r1][c2 + 1] == 1) {
                        c2++;
                    }

                    // Mark all cells in this rectangular group as visited
                    for (int i = r1; i <= r2; i++) {
                        for (int j = c1; j <= c2; j++) {
                            land[i][j] = 0;
                        }
                    }

                    result.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}