class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int i = 0,j = 0;
        int c = 0;
        int sum = 0;
        while(j<k) sum+=arr[j++];
        if(sum >= threshold*k) c++;

        while(i<n && j<n){
            sum=sum-arr[i]+arr[j];
            if(sum >= threshold*k) c++;
            i++;
            j++;
        }
        return c;
    }
}