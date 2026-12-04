class Solution {
    public int countPartitions(int n, int diff, int[] a) 
    {
        final int MOD = 1_000_000_007;
        int totsum=0;
        for(int i:a)totsum+=i;
        if((totsum-diff)<0 || (totsum-diff)%2!=0) return 0;
        int k=(totsum-diff)/2;
        int dp[][]=new int[n][k+1];
        
        if(a[0]==0)dp[0][0]=2;
        else dp[0][0]=1;
        if(a[0]!=0&&a[0]<=k)dp[0][a[0]]=1;
        for(int i=1;i<n;i++)
        {
            for(int sum=0;sum<=k;sum++)
            {
                int nottake=dp[i-1][sum];
                int take=0;
                if(a[i]<=sum) 
                {
                    take=dp[i-1][sum-a[i]];
                }
                dp[i][sum]=(take+nottake);
            }
        }
        return dp[n-1][k];
    }
    public int findTargetSumWays(int[] nums, int target) {
        return countPartitions(nums.length,target,nums);
        
    }
}