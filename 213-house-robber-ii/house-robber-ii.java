class Solution {

    int rob1(int nums[], int idx, int[] dp,int n) {

        if (idx >= n)
            return 0;
        if (dp[idx] != -1)
            return dp[idx];

        int skip = rob1(nums, idx + 1, dp,n);
        int pick = nums[idx] + rob1(nums, idx + 2, dp,n);

        return dp[idx] = Math.max(skip, pick);
    }

    public int rob(int[] nums) {

        if(nums.length==1)return nums[0];

        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        int first = rob1(nums,0,dp,nums.length-1);
        Arrays.fill(dp,-1);
        int second = rob1(nums,1,dp,nums.length);
        return Math.max(first,second);
    }
}