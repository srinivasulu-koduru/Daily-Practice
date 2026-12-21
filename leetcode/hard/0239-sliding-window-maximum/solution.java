class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] r=new int[nums.length-k+1];
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->(nums[b]-nums[a]));
        int index=0;
         for(int i=0;i<k;i++)
         {
            pq.offer(i);
         }
         r[index++]=nums[pq.peek()];
         for(int i=k;i<nums.length;i++)
         {
             int start=i-k+1;
             pq.offer(i);
             while(!pq.isEmpty()&&pq.peek()<start)
             {
                pq.poll();
             }
             r[index++]=nums[pq.peek()];
         }
        return r;
    }
}