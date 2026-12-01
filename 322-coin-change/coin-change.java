class Solution {


    long coin(int[] coins,int amount,int idx,long[][]dp){

        if(idx==coins.length){
            if(amount==0)return 0;
            else{
                return Integer.MAX_VALUE;
            }
        }

        if(dp[idx][amount]!=-1)return dp[idx][amount];

        long skip = coin(coins,amount,idx+1,dp);

        if(coins[idx]>amount) return dp[idx][amount] = skip;

        long pick = 1 + coin(coins,amount-coins[idx],idx,dp);

        return dp[idx][amount] = Math.min(skip,pick);

    }



    public int coinChange(int[] coins, int amount) {

        if(amount==0)return 0;


        long dp[][] = new long[coins.length][amount+1];

        for(int i =0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j] = -1;
            }
        }


        long ans = coin(coins,amount,0,dp);

        if(ans==Integer.MAX_VALUE)return -1;

        return (int)ans;

    }
}