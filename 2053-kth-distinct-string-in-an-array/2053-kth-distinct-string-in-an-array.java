class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
        for(String s : arr){
            if(map.containsKey(s)) map.put(s,map.get(s)+1);
            else map.put(s,1);
        }
        int i = 0;
        for(String key : map.keySet()){
            int val = map.get(key);
            if(val==1){
                i++;
                if(i==k) return key;
            }
        }
        return "";
    }
}