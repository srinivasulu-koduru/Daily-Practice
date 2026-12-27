class Solution {
   static  int min(int a,int b)
    {
        if(a>b)  return b;
        else return a;
    }
    public int maxArea(int[] height) {
        int i=0;
        int j=height.length-1;
        int max=-1;
        while(i<j)
        {
        int h=min(height[i],height[j]);
        int b=j-i;
        int a=h*b;
        if(a>max)
            max=a;
        if(height[i]>height[j])   j--;
        else   i++;
        }
  return max;
}
}