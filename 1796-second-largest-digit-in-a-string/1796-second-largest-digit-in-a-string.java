class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int[] arr = new int[10];
        for(int i=0;i<n;i++){
            int ch = s.charAt(i)-'0';
            if(ch>=0 && ch<=9) arr[ch]++;
        }
        int max = -1;
        int secmax = -1;
        for(int i=0;i<10;i++){
            if(arr[i]!=0){
                if(i>max){
                    secmax = max;
                    max=i;
                }
                else if(i<max && i>secmax) secmax =i;
            }
        }
        
        return secmax==-1 ? -1: secmax;
    }
}