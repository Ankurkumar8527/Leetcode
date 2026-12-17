class Solution {
    public void swap(int i,int j, int[] nums){
        int t =  nums[i];
        nums[i]=nums[j];
        nums[j]=t;
    }
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int i = 0; int j = 0; 
        while(i<n && j<n){
            if(nums[i]!=0) i++;
            if(i<j && nums[i]==0 && nums[j]!=0){
                swap(i,j,nums);
                i++;
            }
           j++;
        }
    }
}