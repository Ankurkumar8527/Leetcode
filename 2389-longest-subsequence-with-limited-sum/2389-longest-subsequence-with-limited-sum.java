class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        int n = nums.length;
        int[] ans = new int[queries.length];
        Arrays.sort(nums);

        for(int i=1;i<n;i++) nums[i]+=nums[i-1];

       
        for(int i=0;i<queries.length;i++){
        int t = 0;
        int lo = 0;
        int hi = n-1;
         while(lo<=hi){
            int mid = lo + (hi-lo)/2;
                if(nums[mid]<=queries[i]){
                t = Math.max(mid+1,t);
                lo = mid+1; 
                }
                else   hi = mid-1;
            }
        ans[i]=t;
       }
       return ans;
    }
}