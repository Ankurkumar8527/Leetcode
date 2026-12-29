class Solution {
    public int subarraySum(int[] nums, int k) {
        // Brute Force 
        int n = nums.length;
        int c = 0;
        int sum = 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            sum+=nums[i];
            if(sum==k) c++;
            if(map.containsKey(sum-k)) c+=map.get(sum-k);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return c;
    }
}