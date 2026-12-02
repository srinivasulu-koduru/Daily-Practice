class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int temp=x;
        if(temp<0) return false;
        while(temp>0)
        {
            int digit=temp%10;
            if(rev>Integer.MAX_VALUE/10||(rev==Integer.MAX_VALUE/10&&digit>7))
                return false;
            if(rev<Integer.MIN_VALUE/10||(rev==Integer.MIN_VALUE/10&&digit<8))
                return false;
            rev=rev*10+digit;
            temp/=10;
        }
        return rev==x;
    }
}