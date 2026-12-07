class Solution {
    int countPairs(int arr[], int target) {
        //  Code Here
        int count=0;
        int i=0;
        int j=arr.length-1;
        while(i<j)
        {
            int sum=arr[i]+arr[j];
            if(sum<target)
            {
               i++;
            }
            else if(sum>target)
            {
                j--;
            }
            else
            {
                if(arr[i]==arr[j])
                {
                    int n=j-i+1;
                    count+=n*(n-1)/2;
                    break;
                }
                int left_count=1;
                int right_count=1;
                while(i+1<j&&arr[i]==arr[i+1])
                {
                    left_count++;
                    i++;
                }
                while(j-1>i&&arr[j]==arr[j-1])
                {
                    right_count++;
                    j--;
                }
                count+=left_count*right_count;
                i++;
                j--;
            }
        }
        return count;
    }
}
