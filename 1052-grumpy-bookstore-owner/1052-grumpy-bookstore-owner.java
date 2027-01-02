class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int n = customers.length;
        int i = 0,j = 0,sum = 0,ans=0,idx = 0,c1 = 0,c2=0;
        while(j<minutes){
            if(grumpy[j]==1) sum+=customers[j];
            j++;
        }
        j--;
        while(j<n){
            if(sum>ans){
                ans = sum;
                c1 = i;
                c2 = j;
            }
            i++;
            j++;
            if(j<n && grumpy[j]==1) sum+=customers[j];
            if(grumpy[i-1]==1) sum-=customers[i-1];
        }

        for(int k=c1;k<=c2;k++){
            grumpy[k]=0;
        }
        ans = 0;
        for(int k=0;k<n;k++){
            if(grumpy[k]==0) ans+=customers[k];
        }
        return ans;
    }
}