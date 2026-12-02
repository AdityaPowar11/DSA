class Solution {

    int edit(String s1 , String s2 , int i , int j,int[][] dp){

        if(i==-1)return j;
        if(j==-1)return i;

        if(dp[i][j]!=-1)return dp[i][j];

        int del =Integer.MAX_VALUE;
        int ins =Integer.MAX_VALUE;
        int rep =Integer.MAX_VALUE;

        if(s1.charAt(i)==s2.charAt(j)){
            return dp[i][j] = edit(s1,s2,i-1,j-1,dp);
        }
        else{
            del = 1 + edit(s1,s2,i-1,j,dp);
            rep = 1 + edit(s1,s2,i-1,j-1,dp);
            ins = 1 + edit(s1,s2,i,j-1,dp);
        }

        return dp[i][j] = Math.min(del,Math.min(rep,ins));

    }
    public int minDistance(String word1, String word2) {


        int[][] dp = new int[word1.length()+1][word2.length()+1];
        
        for(int i =0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }


        return 1+ edit(word1,word2,word1.length()-1,word2.length()-1,dp);
    }
}