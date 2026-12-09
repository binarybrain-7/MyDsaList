class Solution {
    public int maxSubArray(int[] nums) {
          int n = nums.length;
 
        // No non-empty subarray exists.
        if (n == 0) {
            return 0;
        }
 
        long currentSum = nums[0];
        long maxSum = nums[0];
 
        for (int index = 1; index < n; index++) {
            /*
             * Start fresh when carrying the previous
             * subarray would give a smaller sum.
             */
            currentSum = Math.max(
                (long) nums[index],
                currentSum + nums[index]
            );
 
            // Record the best sum found anywhere so far.
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }
 
        return (int)maxSum;
    }
}