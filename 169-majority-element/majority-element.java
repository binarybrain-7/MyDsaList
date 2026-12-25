class Solution {
    public int majorityElement(int[] nums) {
int cnt=1;
int n=nums.length;
int ele=nums[0];
for(int i=1;i<n;i++){
if(nums[i]==ele && cnt>0){
    cnt++;
}else if(cnt>0){
   cnt--; }else{
    ele=nums[i];
    cnt=1;
}
}
return ele;
    }

}
