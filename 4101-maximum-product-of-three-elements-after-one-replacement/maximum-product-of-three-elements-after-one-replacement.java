class Solution {
    public long maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        int secmax=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            if(Math.abs(nums[i])>max)
            {
                
                secmax=max;
                max=Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i])>secmax)
            {
                secmax=Math.abs(nums[i]);
            }
            else
            continue;
        }
        return (long)max*secmax*100000;
    }
}