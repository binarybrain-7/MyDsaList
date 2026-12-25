class Solution {
    public void rotate(int[] nums, int k) {
        int n =nums.length;
        k=k%n;
        if(n<=1) return;
        int newarr[] =new int[k];
        for(int j =0;j<k;j++){
newarr[j]=nums[n-k+j];

        }
        
        for(int i=n-1;i>=k;i--){
            nums[i]=nums[i-k];
        }
        for(int j=0;j<k;j++){
            nums[j]= newarr[j];
            
        }
       
    }
}