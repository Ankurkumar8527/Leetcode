class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int i=0,j=0,sum=0,len=Integer.MAX_VALUE;
        while(j<n && sum<target) sum+=nums[j++];
        if(sum<target) return 0;
        len = Math.min(len,j-i+1);
        j--;
        while(i<n && j<n){
            if(sum<target){
                j++;
                if(j<n) sum+=nums[j];
            }
            while(sum>=target){
                len = Math.min(len,j-i+1);
                sum-=nums[i];
                i++;
            }
        }
        // len = Math.min(len,j-i+1);
        return len;
    }
}