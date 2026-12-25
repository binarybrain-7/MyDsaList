class Solution {
    public static void swap(int arr[], int start, int end){
        while(start<end){
            int temp =arr[start];
            arr[start]= arr[end];
            arr[end]=temp;
            start++;
            end--;

        }
    }
    public void rotate(int[] nums, int k) {
        int n =nums.length;
    
        if(n<=1) return;
        if(k>n){
            k%=n;
        }
       swap(nums,0,n-k-1);
       swap(nums,n-k,n-1);
       swap(nums,0,n-1);

       
    }
}