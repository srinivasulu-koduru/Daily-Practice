class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        long sum=0;
        long max_sum=0;
        for(int i=0;i<k;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            sum+=nums[i];
        }
       if(map.size()==k) max_sum=sum;
        for(int i=k;i<nums.length;i++)
        {
             sum+=nums[i];
             sum-=nums[i-k];
             map.put(nums[i],map.getOrDefault(nums[i],0)+1);
             int re=nums[i-k];
             if(map.get(re)==1) map.remove(re);
             else  map.put(nums[i-k],map.getOrDefault(nums[i-k],0)-1);
             if(map.size()==k)
             max_sum=Math.max(sum,max_sum);

        }
        return max_sum;
        
    }
}