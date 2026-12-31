class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int nz = 0, no=0;
        int i=0;
        int j=0;
        int len = 0;
        int idx = 0;
        while(i<n && j<n){
            if(j<n && nums[j]==0){
                if(nz==0){
                    nz++;
                    idx = j;
                }
                else{
                    len = Math.max(len,j-i-1);
                    i=idx+1;
                    idx = j;
                }
            }
            len = Math.max(len,j-i);
            j++;
            
            
        }
        return len;
    }
}