class Solution {
    public int countSubarray(int[] arr, int k) {
        // code here
        if(k<=1) return 0;
        int count=0;
        int j=0;
        int pro=1;
        for(int i=0;i<arr.length;i++)
        {
            pro*=arr[i];
            while(pro>=k)
            {
                pro/=arr[j];
                j++;
            }
             count+=i-j+1;
            
        }
        return count;
    }
}