class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        //base case
        for(int t=0;t<=amount;t++)
        {
            if(t%coins[0]==0)
            {
                dp[0][t]=t/coins[0];
            }
            else
            dp[0][t]=1000000000;
            
        }
        for(int i=1;i<n;i++)
        {
            for(int t=0;t<=amount;t++)
            {
                int nottake=0+dp[i-1][t];
                int take=1000000000;
                if(coins[i]<=t)
                take=1+dp[i][t-coins[i]];
                dp[i][t]=Math.min(take,nottake);
            }
            
        }

        return dp[n-1][amount]<1000000000?dp[n-1][amount]:-1;

        
    }
}