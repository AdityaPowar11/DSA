class Solution {

    int partition(int[]nums,int idx,int sum ,int [][] dp){

        if(idx==nums.length)return 0;

        if(sum<0)return 0;
        if(sum==0)return dp[idx][sum] =1;
        if(dp[idx][sum]!=-1)return dp[idx][sum];

        int skip = partition(nums,idx+1,sum,dp);
        int pick = partition(nums,idx+1,sum-nums[idx],dp);

        int ans = (skip==1 || pick==1)?1:0;
        return dp[idx][sum] = ans;
    }


    public boolean canPartition(int[] nums) {

        int sum =0;
    
        for(int i =0;i<nums.length;i++){
            sum+=nums[i];
        }

        int[][]dp  =new int[nums.length][sum+1];
        for(int i=0;i<dp.length;i++){
            for(int j =0;j<dp[0].length;j++){
                dp[i][j] = -1;
            }
        }

        if(sum%2==1)return false;

        int ans = partition(nums,0,sum/2,dp);

        return (ans==1)?true:false;
    }
}