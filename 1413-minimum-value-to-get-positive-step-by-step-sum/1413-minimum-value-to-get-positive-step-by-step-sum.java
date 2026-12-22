class Solution {
    public int minStartValue(int[] nums) {
        int n = nums.length;
        int min = 0;
        min = Math.min(min,nums[0]);
        for(int i=1;i<n;i++){
            nums[i]+=nums[i-1];
            min = Math.min(min,nums[i]);
        }
        return 1-min;
    }
}