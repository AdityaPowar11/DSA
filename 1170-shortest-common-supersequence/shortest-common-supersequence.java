class Solution {
    String LCS(String s1, String s2){

        int [][] dp = new int[s1.length()+1][s2.length()+1];
        StringBuilder s = new StringBuilder("");

        for(int i =1 ;i<dp.length;i++){
            for(int j=1;j<dp[0].length;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }
                else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }   

        int i = s1.length();
        int j = s2.length();

        while(i>0 && j>0){
            if(s1.charAt(i-1)==s2.charAt(j-1)){
            s.append(s1.charAt(i-1));
            i--;
            j--;
            }
            else if(dp[i-1][j]>dp[i][j-1])i--;
            else j--;
        }

        s.reverse();

        return s.toString();
    }


    public String shortestCommonSupersequence(String str1, String str2) {

        String lcs = LCS(str1,str2);

        String scs = "";

        int k =0;
        int i =0;
        int j =0;


        while(i<str1.length() && j<str2.length() && k<lcs.length()){

            while(str1.charAt(i)!=lcs.charAt(k)){
                scs+=str1.charAt(i);
                i++;
            }

            while(str2.charAt(j)!=lcs.charAt(k)){
                scs+=str2.charAt(j);
                j++;
            } 

            scs+=lcs.charAt(k);
            i++; j++;
            k++;
        }


        while(i < str1.length()) {
            scs+=str1.charAt(i++);
        }

        while(j < str2.length()) {
            scs += str2.charAt(j++);
        } 

        return scs;


    }
}