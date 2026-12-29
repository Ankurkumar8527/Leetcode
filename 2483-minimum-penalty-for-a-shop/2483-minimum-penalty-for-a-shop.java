class Solution {
    public int bestClosingTime(String customers) {
       int n = customers.length()+1;
       int[] arr = new int[n];
       for(int i=1;i<n;i++){
            if(customers.charAt(i-1)=='Y') arr[i]++;
       }
       for(int i=n-1;i>0;i--){
            if(customers.charAt(i-1)=='N') arr[i]--;
       }
       int max = 0;
    //    int idx = 0;
       for(int i=1;i<n;i++) arr[i]+=arr[i-1];
       for(int i=0;i<n;i++){
            max=Math.max(max,arr[i]);
       }
       for(int i=0;i<n;i++){
        if(arr[i]==max) return i;
       }
       return 0;
    }
}