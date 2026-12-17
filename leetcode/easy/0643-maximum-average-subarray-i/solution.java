class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double r=Integer.MIN_VALUE;
         double sum=0;
        for(int i=0;i<k;i++)
        {
            sum+=nums[i];
        }
        r=Math.max(r,sum/k);
        for(int i=k;i<nums.length;i++)
        {
             sum=sum+nums[i]-nums[i-k];
             r=Math.max(r,sum/k);
        }
   return r;
    }
}