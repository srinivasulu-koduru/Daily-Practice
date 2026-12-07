class Solution {
    public ArrayList<Integer> sumClosest(int[] arr, int target) {
        // code here
        Arrays.sort(arr);
        int i=0;
        int j=arr.length-1;
        ArrayList<Integer> r=new ArrayList<>();
        int min_diff=Integer.MAX_VALUE;
        while(i<j)
        {
            int sum=arr[i]+arr[j];
            if(Math.abs(sum-target)<min_diff)
            {
                min_diff=Math.abs(sum-target);
                r.clear();
                r.add(arr[i]);
                r.add(arr[j]);
            }
            
            if(sum>target)
                j--;
            else if(sum<target)
                i++;
            else
                return r;
                
        }
        return r;
    }
}