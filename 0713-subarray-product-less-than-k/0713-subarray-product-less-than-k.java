class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n = nums.length;
        int i = 0;
        // int j = 0;
        int p = 1;
        int c = 0;
        if(k<=1) return 0;

        for(int j=0;j<n;j++){
            p*=nums[j];
            while(i<=j && p>=k){
                p/=nums[i++];
            }
            c+=(j-i+1);
        }
        return c;
    }
}