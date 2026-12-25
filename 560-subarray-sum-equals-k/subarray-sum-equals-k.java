import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // empty prefix sum of 0 occurs once

        int prefixSum = 0;
        int cnt = 0;

        for (int num : nums) {
            prefixSum += num;
            // If (prefixSum - k) appeared before, each occurrence forms a subarray summing to k
            cnt += prefixCount.getOrDefault(prefixSum - k, 0);
            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
        }

        return cnt;
    }
}