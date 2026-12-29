class Solution {
    public int subarraySum(int[] nums, int k) {
        // Brute Force 
        int n = nums.length;
        int c = 0;
        for(int i=0;i<n;i++){
            int sum = nums[i];
            for(int j=i+1;j<n;j++){
                if(sum==k) c++;
                sum+=nums[j];
            }
            if(sum==k) c++;
        }
        return c;
    }
}