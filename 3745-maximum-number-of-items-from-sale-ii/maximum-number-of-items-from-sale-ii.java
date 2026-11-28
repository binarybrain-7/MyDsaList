import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            if (item[0] > maxFactor) {
                maxFactor = item[0];
            }
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
        }

        // Count occurrences of each factor value
        long[] factorCount = new long[maxFactor + 1];
        for (int[] item : items) {
            factorCount[item[0]]++;
        }

        // totalDivisible[f] = number of items j with factor[j] divisible by f (including f itself)
        long[] totalDivisible = new long[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (factorCount[f] == 0) {
                continue;
            }
            for (int mult = f; mult <= maxFactor; mult += f) {
                totalDivisible[f] += factorCount[mult];
            }
        }

        // Collect profitable 2-item bundle opportunities (cost < 2 * minPrice)
        long singlePairCost = minPrice * 2;
        long[] bundlePrices = new long[n];
        int bundleCount = 0;

        for (int[] item : items) {
            int f = item[0];
            long price = item[1];
            long gain = totalDivisible[f] - 1;
            if (gain > 0 && price < singlePairCost) {
                // Expand gain entries grouped by price, or sort prices and aggregate
                bundlePrices[bundleCount++] = price;
            }
        }

        // Even better: group gain by price using sorted price-gain pairs
        long[][] pairs = new long[n][2];
        int pairCount = 0;
        for (int[] item : items) {
            int f = item[0];
            long price = item[1];
            long gain = totalDivisible[f] - 1;
            if (gain > 0 && price < singlePairCost) {
                pairs[pairCount][0] = price;
                pairs[pairCount][1] = gain;
                pairCount++;
            }
        }

        Arrays.sort(pairs, 0, pairCount, (a, b) -> Long.compare(a[0], b[0]));

        long remBudget = budget;
        long totalItems = 0;

        for (int i = 0; i < pairCount; i++) {
            long price = pairs[i][0];
            long gain = pairs[i][1];
            if (remBudget < price) {
                break;
            }
            long boostedCopies = Math.min(gain, remBudget / price);
            totalItems += boostedCopies * 2;
            remBudget -= boostedCopies * price;
        }

        if (remBudget >= minPrice) {
            totalItems += remBudget / minPrice;
        }

        return (int) totalItems;
    }
}