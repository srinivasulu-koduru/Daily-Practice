class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       int max_one=0;
       int p_count=0;
       for(int i=0;i<nums.length;i++)
       {
            if(nums[i]==1)  p_count++;
            else  p_count=0;
         max_one=Math.max(max_one,p_count);
       }
       return max_one;
    }
}