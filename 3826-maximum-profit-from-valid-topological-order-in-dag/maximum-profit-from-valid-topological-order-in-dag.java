import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // Fast path: if there are no dependencies, sort scores ascending
        // so larger scores get larger multipliers.
        if (edges.length == 0) {
            int[] sorted = score.clone();
            Arrays.sort(sorted);
            int total = 0;
            for (int i = 0; i < n; i++) {
                total += sorted[i] * (i + 1);
            }
            return total;
        }

        // need[v] is a bitmask of all prerequisites u such that u -> v
        int[] need = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            need[v] |= (1 << u);
        }

        int fullMask = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask <= fullMask; mask++) {
            int cur = dp[mask];
            if (cur == -1) continue; // unreachable state

            int pos = Integer.bitCount(mask) + 1;

            // Try adding every unvisited node whose prerequisites are already met
            for (int i = 0; i < n; i++) {
                int bit = 1 << i;
                if ((mask & bit) == 0 && (mask & need[i]) == need[i]) {
                    int nextMask = mask | bit;
                    int val = cur + score[i] * pos;
                    if (val > dp[nextMask]) {
                        dp[nextMask] = val;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}