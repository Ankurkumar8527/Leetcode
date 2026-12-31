class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = 0;
        int sum = 0;
        int len = Integer.MAX_VALUE;
        while(j<n && sum<target) sum+=nums[j++];
        j--; 
        if(sum<target) return 0;
        len = Math.min(len,j-i+1);

        while(i<n && j<n){
            if(sum<target){
                j++;
                if(j<n) sum+=nums[j];
            }
            if(sum>=target){
                len = Math.min(len,j-i+1);
                sum-=nums[i];
                i++;
            }
        }
        return len;
    }
}