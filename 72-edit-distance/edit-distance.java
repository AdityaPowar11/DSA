class Solution {

    int edit(String s1 , String s2 , int i , int j,int[][] dp){

        if(i==-1)return j;
        if(j==-1)return i;


        if(dp[i][j]!=-1)return dp[i][j];

            int delete =Integer.MAX_VALUE;
            int insert = Integer.MAX_VALUE;
            int replace = Integer.MAX_VALUE;


        if(s1.charAt(i)==s2.charAt(j))return dp[i][j] = edit(s1,s2,i-1,j-1,dp);
        else{

            delete = 1 + edit(s1,s2,i-1,j,dp);
            insert = 1 + edit(s1,s2,i-1,j-1,dp);
            replace = 1 + edit(s1,s2,i,j-1,dp);
        }

        return dp[i][j] = Math.min(delete,Math.min(insert,replace));

    }
    public int minDistance(String word1, String word2) {

        int [][] dp = new int[word1.length() +1][word2.length()+1];

        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }


        return 1 + edit(word1,word2,word1.length()-1,word2.length()-1,dp);


    }
}