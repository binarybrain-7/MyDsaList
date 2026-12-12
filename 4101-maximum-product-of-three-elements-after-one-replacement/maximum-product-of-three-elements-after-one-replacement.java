class Solution {
    public long maxProduct(int[] nums) {
        long maxAbs1 = 0;
        long maxAbs2 = 0;

        for (int num : nums) {
            long absVal = Math.abs((long) num);
            if (absVal > maxAbs1) {
                maxAbs2 = maxAbs1;
                maxAbs1 = absVal;
            } else if (absVal > maxAbs2) {
                maxAbs2 = absVal;
            }
        }

        return maxAbs1 * maxAbs2 * 100000L;
    }
}