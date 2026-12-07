class Solution {
    public int maxArea(int[] height) {
       int r=0;
       int i=0;
       int j=height.length-1;
       while(i<j)
       {
         int h=min(height[i],height[j]);
         int b=j-i;
         r=Math.max(r,h*b);
         if(height[i]>height[j])
            j--;
        else
            i++;
       }
       return r;
    }
    static int min(int a,int b)
    {
        if(a>b) return b;
        else return a;
    }
}