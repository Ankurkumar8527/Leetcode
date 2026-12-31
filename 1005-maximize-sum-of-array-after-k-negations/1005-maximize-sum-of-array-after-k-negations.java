class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        int i = 0;
        while(k-->0){
            nums[i]=-nums[i];
            Arrays.sort(nums);
            if(nums[i]>0 && k%2==0) break; 
        }
        int sum = 0;
        for(int val : nums) sum+=val;
        return sum;
    }
}