class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        String ans = "";
        for(int i=0;i<n;i++){
            ans+=words[i];
            if(s.startsWith(ans) && s.length()==ans.length()) return true;
        }
        return false;
    }
}