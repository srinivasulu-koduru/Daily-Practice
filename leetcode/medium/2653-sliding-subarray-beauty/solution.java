class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int[] r=new int[nums.length-k+1];
        int index=0;
       
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<k;i++)
        {
            if(nums[i]<0)
                map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
      for(int i=k;i<=nums.length;i++)
      {
        int y=x;
        boolean flag=true;
        for(int j=-50;j<0;j++)
        {
            if(map.containsKey(j))
            {
                y-=map.get(j);
                if(y==0)
                {
                    r[index++]=j;
                    flag=false;
                    break;
                }
            }
        }
        if(flag)
            r[index++]=0;
        if(i==nums.length) 
            break;
        if(nums[i-k]<0)
        {
            int freq=map.get(nums[i-k]);
            if(freq==1)
            {
               map.remove(nums[i-k]);
            }
            else
            {
                map.put(nums[i-k],freq-1);
            }
        }
        if(nums[i]<0)
             map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        
      }
      return r;
    }
}