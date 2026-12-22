class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int i = 0, j = 0, c = 1;
        while( j<n){
            if(nums[i]==nums[j]) j++;
            else if(nums[i]!=nums[j]){
                i++;
                nums[i]=nums[j];
                c++;
                j++;
            }
        }
        return c;
    }
}