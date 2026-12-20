class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;

        for (int i = 0; i < n; i++) {
            int minVal = nums[i];
            int maxVal = nums[i];
            for (int j = i; j < n; j++) {
                if (nums[j] < minVal) minVal = nums[j];
                if (nums[j] > maxVal) maxVal = nums[j];
                ans += (long) maxVal - minVal;
            }
        }
        return ans;
    }
}