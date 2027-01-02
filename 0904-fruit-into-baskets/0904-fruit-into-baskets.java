class Solution {
    public int totalFruit(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        int i = 0, j = 0, len = 0;
        while(j<n){
            if(map.containsKey(nums[j])){ 
                map.put(nums[j],map.get(nums[j])+1);
            }
            else {
                map.put(nums[j],1);
            }
            while(map.size()>2){
                int freq = map.get(nums[i]);
                if(freq==1) map.remove(nums[i]);
                else map.put(nums[i],freq-1);
                i++;
            }
            len = Math.max(len,j-i+1);
            j++;
        }
        return len;
    }
}