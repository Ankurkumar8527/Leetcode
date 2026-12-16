class Solution {
    public void swap(int i,int j,int[] nums){
        int t = nums[i];
        nums[i]=nums[j];
        nums[j]=t;
    }
    public void reverse(int i,int j,int[] nums){
        while(i<=j){
            swap(i,j,nums);
            i++;
            j--;
        }
    }
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k=k%n;
        reverse(0,n-k-1,nums);
        reverse(n-k,n-1,nums);
        reverse(0,n-1,nums);   
    }
}