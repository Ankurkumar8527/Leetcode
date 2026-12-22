class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int s = 0;
        for(int ele : nums) s+=ele;
        int realSum = n*(n+1)/2;
        return realSum-s;
    }
}