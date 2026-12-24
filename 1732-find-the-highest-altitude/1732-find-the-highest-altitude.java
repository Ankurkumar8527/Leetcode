class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int p = 0;
        int maxgain = 0;
        for(int i=0;i<n;i++){
            p = gain[i]+p;
            maxgain = Math.max(maxgain,p);
        }
        return maxgain;
    }
}