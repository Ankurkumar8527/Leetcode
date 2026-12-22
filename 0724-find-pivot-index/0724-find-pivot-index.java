class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        if(n==1) return 0;
        int[] suffixSum = new int[n];
        suffixSum[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            suffixSum[i]=suffixSum[i+1] + nums[i];
        }
        int prefixSum = 0;
        if(suffixSum[1]==0) return 0;
        for(int i=1;i<n-1;i++){
            prefixSum+=nums[i-1];
           if(prefixSum==suffixSum[i+1]) return i;
        }
        prefixSum+=nums[n-2];
        if(prefixSum==0) return n-1;
        return -1;
    }
}