class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
       int low=0;
       int high  = n-1;
       int ans=0;
       int curr =0;
       while(low<high){
curr=  (high-low)*Math.min(height[low],height[high]);
if(height[low]<height[high]){
    low++;
}else if(height[low]>height[high]){
high--;
}else{
    low++;
    high--;
}
ans=Math.max(ans,curr);
       }
       return ans;
    }
}