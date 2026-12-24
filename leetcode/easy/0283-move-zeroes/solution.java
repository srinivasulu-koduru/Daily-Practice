class Solution {
    public void moveZeroes(int[] nums) {
        int i=0;
        int j=0;
        while(i<nums.length)
        {
        while(i<nums.length-1&&nums[i]==0)
        {
            i++;
        }
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
        i++;
        j++;
    }
    }
}