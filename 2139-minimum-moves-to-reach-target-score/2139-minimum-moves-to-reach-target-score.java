class Solution {
    public int minMoves(int target, int maxDoubles) {
        int ans = 0;
        if(maxDoubles==0) return target-1;
        while(target!=1){
            if(maxDoubles==0){
                ans+=target-1;
                break;
            }
            else if(target%2!=0) target-=1;
            else if(target%2==0 && maxDoubles!=0){
                target/=2;
                maxDoubles--;
            }
            ans++;
        }
        return ans;
    }
}