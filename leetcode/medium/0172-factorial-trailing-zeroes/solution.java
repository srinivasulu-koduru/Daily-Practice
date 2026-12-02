class Solution {
    public int trailingZeroes(int n) {
        int a=5;
        int r=0;
        while(n/a!=0)
        {
            r+=n/a;
            a*=5;
        }
        return r;
    }
}