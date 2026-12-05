class Solution {

    int cost(int i,int j ,int[] arr,int[][]dp){

        if(i>j)return 0;

        if(dp[i][j]!=-1)return dp[i][j];

        int min = Integer.MAX_VALUE;

        for(int k=i;k<=j;k++){
            int len = arr[j+1] - arr[i-1];
            int ans = cost(i,k-1,arr,dp) + cost(k+1,j,arr,dp) + len;
            min = Math.min(min,ans);
        }

        return dp[i][j] = min;
    }

    public int minCost(int n, int[] cuts) {

        int m = cuts.length+2;

        int arr[] = new int[m];
        int [][]dp = new int[m][m];

        for(int i=0;i<m;i++){
            for(int j =0;j<m;j++)dp[i][j]=-1;
        }

        int i;
        for(i =0;i<cuts.length;i++){
            arr[i] = cuts[i];
        }

        arr[i++] = 0;
        arr[i] =n;
        
        Arrays.sort(arr);

        return cost(1,m-2,arr,dp);
    }
}