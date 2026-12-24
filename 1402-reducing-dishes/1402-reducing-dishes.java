class Solution {
    public int maxSatisfaction(int[] s) {
        int n = s.length;
        int[] prefix = new int[n];
        Arrays.sort(s);
        prefix[n-1]=s[n-1];
        int idx = 0;
        for(int i=n-2;i>=0;i--){
            prefix[i]=s[i]+prefix[i+1];
            if(prefix[i]<0){
                idx = i+1;
                break;
            }
        }
        int ans = 0;
        for(int i=idx;i<n;i++)  ans+=prefix[i];
        return ans>0 ? ans : 0;
    }
}