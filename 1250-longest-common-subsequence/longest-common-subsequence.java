class Solution {

    int LCS(String s1,String s2 ,int i , int j ,int [][] dp){

        if(i==s1.length() || s2.length()==j)return 0;

        if(dp[i][j]!=-1)return dp[i][j];

        int ans = 0;

        if(s1.charAt(i)==s2.charAt(j)){
            ans = 1 + LCS(s1,s2,i+1,j+1,dp); 
            return dp[i][j] = ans;
        }
        else{
            int skip_i = LCS(s1,s2,i+1,j,dp);
            int skip_j = LCS(s1,s2,i,j+1,dp);
            return dp[i][j] = Math.max(skip_i,skip_j);
        }

    }

    public int longestCommonSubsequence(String text1, String text2) {

        int [][] dp = new int[text1.length()+1][text2.length()+1];
    
        for(int i =1;i<=text1.length();i++){
            for(int j=1;j<=text2.length();j++){

                if(text1.charAt(i-1)==text2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }
                else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                } 
            }
        }

        return dp[text1.length()][text2.length()];


    }
}