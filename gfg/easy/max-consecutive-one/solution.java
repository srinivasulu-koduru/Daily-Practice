class Solution {
    public int maxConsecBits(int[] arr) {
        // code here
        int zero_count=0;
        int one_count=0;
        int max_count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==1)
            {
                one_count++;
                max_count=Math.max(one_count,max_count);
                zero_count=0;
            }
            else
            {
                zero_count++;
                max_count=Math.max(zero_count,max_count);
                one_count=0;
            }
        }
        return max_count;
    }
}
