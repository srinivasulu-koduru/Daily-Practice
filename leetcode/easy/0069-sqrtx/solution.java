class Solution {
    public int mySqrt(int x) {
       int left=1;
       int right=x/2;
       if(x<2) return x;
       while(left<=right)
       {
           long  mid=left+(right-left)/2;
           long  s=mid*mid;
           if(s==x)
           {
              return (int)mid;
           }
           else if(s>x)
           {
              right=(int)mid-1;
           }
           else
           {
              left=(int)mid+1;
           }
       } 
       return right;
    }
}