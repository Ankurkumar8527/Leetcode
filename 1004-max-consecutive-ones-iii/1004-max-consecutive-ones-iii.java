class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int flip = 0;
        int i=0;
        int j=0;
        int maxlen = 0;
        while(i<n && j<n){
           if(nums[j]==0) flip++;
           while(flip>k){
            maxlen = Math.max(maxlen,j-i);
            if(nums[i]==0) flip--;
            i++;
           }
           j++;
        }
        maxlen = Math.max(maxlen,j-i);
        return maxlen;
    }
}