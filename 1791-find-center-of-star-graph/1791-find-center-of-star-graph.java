class Solution {
    public int findCenter(int[][] edges) {
        int ans = 0;
        int a = edges[0][0];
        int b = edges[0][1];
        int c = edges[1][0];
        int d = edges[1][1];
        if(a==b || a==c || a==d) return a;
        if(b==a || b==c || b==d) return b;
        if(c==a || c==b || c==d) return c;
        return d;
    }
}