class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        ArrayList<Integer> r=new ArrayList<>();
        for(int i=0;i<k;i++)
        {
            if(arr[i]<0)
                pq.offer(i);
        }
        if(pq.isEmpty())
            r.add(0);
        else
             r.add(arr[pq.peek()]);
        for(int i=k;i<arr.length;i++)
        {
            while(!pq.isEmpty()&&pq.peek()<=i-k)
                pq.poll();
            
           if(arr[i]<0)
                pq.offer(i);
            if(pq.isEmpty())
                r.add(0);
            else
                r.add(arr[pq.peek()]);
        }
        return r;
    }
}