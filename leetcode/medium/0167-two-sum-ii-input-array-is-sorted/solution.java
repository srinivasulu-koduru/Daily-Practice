class Solution {
    public int[] twoSum(int[] a, int target) {
      int i=0;
      int j=a.length-1;
    while(i<j)
    {
      int sum=a[i]+a[j];
      if(sum==target)
        return (new int[]{i+1,j+1});
      else if(sum>target)
        j--;
     else
      i++;
    }
    return (new int[]{0,0});
    }
}