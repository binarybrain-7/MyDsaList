class Solution {
    public int pivotIndex(int[] nums) {
       int leftSum=0;
       int rightSum=0;
       int low=0;
       int high=1;
       int  n=nums.length;
       for(int i=1;i<n;i++){
        rightSum+=nums[i];
       }
      while(high<n){
if(leftSum==rightSum){
    return low;
}
leftSum+=nums[low];
low++;
rightSum-=nums[high];
high++;
      }
      if(leftSum==0){
        return n-1;
      }
      return -1;
    }
}