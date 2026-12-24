class Solution {
    public boolean judgeSquareSum(int c) {
        long i = 0;
        long j = (int)Math.sqrt(c);
        while(i<=j){
            long a = i*i;
            long b = j*j;
            if(a+b==c) return true;
            else if(a+b>c) j--;
            else i++;
        }
        return false;
    }
}