class Solution {
    public int pivotInteger(int n) {
        int sum = 0;
        for(int i=n;i>=1;i--){
            int sn = i*(i+1)/2;
            sum+=i;
            if(sum==sn) return i;
        }
        return -1;
    }
}