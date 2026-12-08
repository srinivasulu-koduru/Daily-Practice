class Solution {
    public int maxOnes(int arr[], int k) {
        // code here
        int i=0;
        int zero_count=0;
        int max_c=0;
        for(int j=0;j<arr.length;j++)
        {
            if(arr[j]==0)
                zero_count++;
            while(zero_count>k)
            {
                if(arr[i]==0)
                {
                    zero_count--;
                }
                i++;
            }
            max_c=Math.max(max_c,j-i+1);
        }
        return max_c;
        
    }
}