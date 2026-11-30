import java.util.Arrays;

class Solution {

    int helper(int n, int i,int[][]dp) {
        if (n == 0 )return 0;
        if (i * i > n)
            return Integer.MAX_VALUE;

        if(dp[n][i]!=-1)return dp[n][i];

        int pick = helper(n - i * i, i,dp);

        if (pick != Integer.MAX_VALUE) {
            pick = 1 + pick;
        }
        int skip = helper(n, i + 1,dp);

        return dp[n][i] = Math.min(pick, skip);
    }

    public int numSquares(int n) {

        if(n==1)return 1;

        int[][] dp = new int[n+1][(n/2) + 1];

        for(int i =0;i<dp.length;i++){
            for(int j =0;j<dp[0].length;j++){
                dp[i][j] =-1;
            }
        }

        return helper(n, 1,dp);

    }
}