class Solution {
    public int trap(int[] height) {
      int left=0;
      int right=height.length-1;
      int left_max=0;
      int right_max=0;
      int water=0;
      while(left<right)
      {
          
                 left_max=Math.max(left_max,height[left]);
                 water+=left_max-height[left];
                 left++;
          
         
      }
      return water;

    }
}