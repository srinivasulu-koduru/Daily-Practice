class Solution {
    public int trap(int[] height) {
       int left=0;
       int right=height.length-1;
       int l_h=height[left];
       int r_h=height[right];
       int s_w=0;
       while(left<right)
       {
        if(l_h<r_h)
        {
         left++;
         l_h=Math.max(l_h,height[left]);
         s_w+=l_h-height[left];
         
        }
        else
        {
            right--;
         r_h=Math.max(r_h,height[right]);
         s_w+=r_h-height[right];
        
        }
       }
       return s_w ;
    }
}