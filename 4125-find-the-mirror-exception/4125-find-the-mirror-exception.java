class Solution {
    public int reverse(int num){
        int x = 0;
        while(num>0){
            int d = num%10;
            x=x*10+d;
            num/=10;
        }
        return x;
    }
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums) set.add(num);

        for(int num : nums){
            int rev = reverse(num);
            if(!set.contains(rev)) return num;
        }

        return -1;
    }
}