class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

      
        long prod1 = (long) nums[n - 1] * nums[n - 2];
 
        long prod2 = (long) nums[0] * nums[1];

      
        long prod3 = Math.abs((long) nums[0] * nums[n - 1]);

        long bestPair = Math.max(Math.max(prod1, prod2), prod3);
        return bestPair * 100000L;
    }
}