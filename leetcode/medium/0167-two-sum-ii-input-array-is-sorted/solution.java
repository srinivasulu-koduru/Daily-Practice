class Solution {
    public int[] twoSum(int[] a, int target) {
     HashMap<Integer,Integer> map=new HashMap<>();
     for(int i=0;i<a.length;i++)
     {
         map.put(a[i],i);
     }
     for(int i=0;i<a.length;i++)
     {
          int req=target-a[i];
          if(map.containsKey(req))
            return (new int[]{i+1,map.get(req)+1});
     }
     return (new int[]{0,0});
}
}