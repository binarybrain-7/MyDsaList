class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long subCost = prefCost[i] - prefCost[j];
                long suffixAfterI = totalCost - prefCost[i];
                long candidate = dp[j]
                        + (prefNum[i] + k) * subCost
                        + k * suffixAfterI;
                if (candidate < dp[i]) {
                    dp[i] = candidate;
                }
            }
        }

        return dp[n];
    }
}